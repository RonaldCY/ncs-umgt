package org.hkp.streams2.base.controller;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.SignatureException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.val;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dao.internal_no_pics_user.InternalNoPicsUserDao;
import org.hkp.streams2.base.dao.internal_pics_user.InternalPicsUserDao;
import org.hkp.streams2.base.dao.pics_fda_posting.PostingWrapper;
import org.hkp.streams2.base.dto.internal_pics_user.PrivilegeItem;
import org.hkp.streams2.base.dto.internal_pics_user.search.InternalUserInfo;
import org.hkp.streams2.base.dto.login.DpLoginRequest;
import org.hkp.streams2.base.dto.login.GenerateDPTokenRequest;
import org.hkp.streams2.base.dto.login.NonPicsLoginRequest;
import org.hkp.streams2.base.feign.DPServiceClient;
import org.hkp.streams2.base.model.InternalNoPicsUser;
import org.hkp.streams2.base.model.InternalPicsUser;
import org.hkp.streams2.base.response.ResponseWrapper;
import org.hkp.streams2.base.response.SystemResponseHelper;
import org.hkp.streams2.base.service.*;
import org.hkp.streams2.base.util.JwtUtil;
import org.infinispan.client.hotrod.RemoteCacheManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("internal-usr-mgmt-svc")
public class LoginController {

    private final Logger logger = LogManager.getLogger(LoginController.class);
    @Value("#{new Boolean('${cookie.secure}')}")
    private Boolean cookieSecure;
    @Autowired
    private DPServiceClient dpServiceClient;
    @Autowired
    private InternalNoPicsUserService internalNoPicsUserService;
    @Autowired
    private InternalPicsUserService internalPicsUserService;
    @Autowired
    private SysMailService sysMailService;
    @Autowired
    private InternalUserService internalUserService;
    @Autowired
    private PicsFdaPostingService picsFdaPostingService;
    @Autowired
    private PicsFdaPostHistoryService picsPostHistoryService;

    @PostMapping(value = "/api/v1/internal/authorization/logout")
    public ResponseEntity<ResponseWrapper> logout(
            @CookieValue(name = "access_token", required = false) String accessToken,
            HttpServletResponse response) {

        logger.info("========== Logout Process Started ==========");

        if(StringUtils.isBlank(accessToken)){
            logger.warn("Logout attempted without access_token cookie");
            return ResponseEntity.status(401).body(new ResponseWrapper("1.Unauthorized - No access token"));
        }

        String accId = null;
        try {
            accId = JwtUtil.getUsernameFromToken(accessToken);
            logger.info("Logout request for accId: {}", accId);
        } catch (Exception e) {
            logger.error("Failed to parse access_token during logout: {}", e);
            return ResponseEntity.status(401).body(new ResponseWrapper("Invalid access token"));
        }

        if(StringUtils.isBlank(accId)){
            logger.warn("Logout failed - accId is blank after token parsing");
            return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized"));
        }

        val deleteCookie =
                ResponseCookie.from("access_token", "")
                        .path("/")
                        .maxAge(0)
                        .httpOnly(true)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();

        val deleteLoggedInCookie =
                ResponseCookie.from("dp_logged_in", "")
                        .path("/")
                        .maxAge(0)
                        .httpOnly(false)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();

        response.addHeader(HttpHeaders.SET_COOKIE, deleteCookie.toString());
        response.addHeader(HttpHeaders.SET_COOKIE, deleteLoggedInCookie.toString());

        logger.info("Logout successful for accId: {}", accId);
        logger.info("========== Logout Process Completed ==========");

        return SystemResponseHelper.ok("logout successfully", "");
    }
    @PostMapping("/api/v1/internal/authorization/dpToken/generate/proxy")
    public ResponseEntity<ResponseWrapper> generateDPTokenForLoginPage(
            @RequestBody GenerateDPTokenRequest request,
            HttpServletResponse response){

        logger.info("----- Internal Login - Generate DP Token for ui : %s -----".formatted(request.getUi()));
        String token = null;
        if(StringUtils.isBlank(request.getUi())){
            return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized"));
        }

        val postingList = picsPostHistoryService.findActivePostingByUi(request.getUi());

        InternalNoPicsUser internalUser = null;
        if(CollectionUtils.isEmpty(postingList)){
            internalUser = internalUserService.getInternalNoPicsUserByUi(request.getUi());
        }

        if(CollectionUtils.isEmpty(postingList) && internalUser == null){
            return ResponseEntity.status(530).body(new ResponseWrapper("Invalid Login"));
        }

        if(internalUser != null){
            sysMailService.sendOtpForInternalNonPics(internalUser.getId(), internalUser.getEmail());
            token = JwtUtil.generateTokenForDp(String.valueOf(internalUser.getOfficerUi()), "N",request.getUi());
        }
        InternalPicsUser internalPicsUser = internalPicsUserService.getInternalPicsUserByUi(request.getUi());
        if(internalPicsUser != null){
            token = JwtUtil.generateTokenForDp(String.valueOf(internalPicsUser.getAkPost()), "P", request.getUi());
        }

        val cookie =
                ResponseCookie.from("dp_token", token).maxAge(5 * 3600)
                        .path("/")
                        .httpOnly(true)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());

        return SystemResponseHelper.ok("Generate Token Success", null);
    }
    @GetMapping(value = "/api/v1/internal/authorization/postings")
    public ResponseEntity<ResponseWrapper> getPostingsByDpToken(
            @CookieValue(name = "dp_token", required = false) String dpToken,
            HttpServletResponse response) {

        logger.info("========== Get Postings By DP Token Started ==========");

        if(StringUtils.isBlank(dpToken)){
            logger.warn("Get postings attempted without dp_token cookie");
            return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized - No DP token"));
        }

        String ui = null;
        try {
            ui = JwtUtil.getUsernameFromDpToken(dpToken);
            logger.info("Get postings request for ui: {}", ui);
        } catch (Exception e) {
            logger.error("Failed to parse dp_token: {}", e);
            return ResponseEntity.status(401).body(new ResponseWrapper("Invalid DP token"));
        }

        if(StringUtils.isBlank(ui)){
            logger.warn("Get postings failed - ui is blank after token parsing");
            return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized"));
        }

        InternalNoPicsUser internalUser = null;
        switch (JwtUtil.getLoginTypeFromDpToken(dpToken)) {
            case "P":
                logger.info("Login type identified as P for ui: {}", ui);
                logger.info("Fetching active postings for ui: {}", ui);
                val postingList = picsPostHistoryService.findActivePostingByUi(ui);
                logger.info("Found {} active postings for ui: {}", postingList != null ? postingList.size() : 0, ui);
                logger.info("Returning P postings for ui: {}, count: {}", ui, postingList != null ? postingList.size() : 0);
                logger.info("========== Get Postings By DP Token Completed (P) ==========");
                return SystemResponseHelper.ok("Get Active Posting Successfully", new PostingWrapper("P", postingList, null));
            case "N":
                logger.info("Login type identified as NONPICS for ui: {}", ui);
                internalUser = internalUserService.getInternalNoPicsUserByUi(ui);
                if(internalUser == null){
                    logger.warn("Invalid login - no postings and no Non-PICS user found for ui: {}", ui);
                    return ResponseEntity.status(530).body(new ResponseWrapper("Invalid login"));
                }
                logger.info("Returning Non-PICS user info for ui: {}", ui);
                logger.info("========== Get Postings By DP Token Completed (Non-PICS) ==========");
                return SystemResponseHelper.ok("Get Active Posting Successfully", new PostingWrapper("N", null, internalUser));
            default:
                logger.warn("Invalid login type in DP token for ui: {}", ui);
                return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized - Invalid login type"));
        }
    }
    @PostMapping("/api/v1/internal/authorization/non-pics/dpToken/generate")
    public ResponseEntity<ResponseWrapper> generateDPTokenForNonPics(@RequestBody GenerateDPTokenRequest request,
                                                                     HttpServletResponse response){

        logger.info("========== Generate DP Token for Non-PICS Started ==========");

        if(request == null){
            logger.warn("Generate DP Token for Non-PICS failed - request body is null");
            return ResponseEntity.status(400).body(new ResponseWrapper("Bad Request - Missing request body"));
        }

        logger.info("Generate DP Token for Non-PICS - ui: {}", request.getUi());

        if(StringUtils.isBlank(request.getUi())){
            logger.warn("Generate DP Token for Non-PICS failed - ui is blank");
            return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized"));
        }

        logger.info("Looking up Non-PICS user by ui: {}", request.getUi());
        InternalNoPicsUser internalNoPicsUser = internalNoPicsUserService.getInternalNoPicsUserByUi(request.getUi());

        if(internalNoPicsUser == null){
            logger.warn("Generate DP Token for Non-PICS failed - user not found for ui: {}", request.getUi());
            return ResponseEntity.status(530).body(new ResponseWrapper("Invalid Login"));
        }

        logger.info("Non-PICS user found - id: {}, email: {}", internalNoPicsUser.getId(), internalNoPicsUser.getEmail());

        try {
            sysMailService.sendOtpForInternalNonPics(internalNoPicsUser.getId(), internalNoPicsUser.getEmail());
            logger.info("OTP email sent successfully to: {}", internalNoPicsUser.getEmail());
        } catch (Exception e) {
            logger.error("Failed to send OTP email to {}: {}", internalNoPicsUser.getEmail(), e);
            return ResponseEntity.status(500).body(new ResponseWrapper("Failed to send OTP email"));
        }

        logger.info("Generating DP token for Non-PICS user - officerUi: {}, ui: {}", internalNoPicsUser.getOfficerUi(), request.getUi());
        String token;
        try {
            token = JwtUtil.generateTokenForDp(internalNoPicsUser.getOfficerUi(), "N", request.getUi());
            logger.info("DP token generated successfully for Non-PICS user ui: {}", request.getUi());
        } catch (Exception e) {
            logger.error("Failed to generate DP token for ui {}: {}", request.getUi(), e);
            return ResponseEntity.status(500).body(new ResponseWrapper("Failed to generate token"));
        }

        // Secure token cookie - JS cannot read
        val cookie =
                ResponseCookie.from("dp_token", token).maxAge(5 * 3600)
                        .path("/")
                        .httpOnly(true)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();

        // Flag cookie - JS can read (no sensitive data)
        val flagCookie =
                ResponseCookie.from("dp_logged_in", "true").maxAge(5 * 3600)
                        .path("/")
                        .httpOnly(false)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();

        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
        response.addHeader(HttpHeaders.SET_COOKIE, flagCookie.toString());
        logger.info("Cookies set - dp_token (httpOnly), dp_logged_in for ui: {}", request.getUi());

        // Return non-sensitive info in response body
        Map<String, Object> responseData = new HashMap<>();
        responseData.put("loginType", "N");
        responseData.put("ui", request.getUi());

        logger.info("========== Generate DP Token for Non-PICS Completed Successfully ==========");
        return ResponseEntity.ok(new ResponseWrapper(responseData));
    }
    @PostMapping("/api/v1/internal/authorization/pics/dpToken/generate")
    public ResponseEntity<ResponseWrapper> generateDPTokenForPics(@RequestBody GenerateDPTokenRequest request,
                                                                  HttpServletResponse response){

        logger.info("========== Generate DP Token for PICS Started ==========");

        if(request == null){
            logger.warn("Generate DP Token for PICS failed - request body is null");
            return ResponseEntity.status(400).body(new ResponseWrapper("Bad Request - Missing request body"));
        }

        logger.info("Generate DP Token for PICS - ui: {}", request.getUi());

        if(StringUtils.isBlank(request.getUi())){
            logger.warn("Generate DP Token for PICS failed - ui is blank");
            return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized"));
        }

        logger.info("Looking up PICS user by ui: {}", request.getUi());
        InternalPicsUser internalPicsUserByUi = internalPicsUserService.getInternalPicsUserByUi(request.getUi());

        if(internalPicsUserByUi == null){
            logger.warn("Generate DP Token for PICS failed - user not found for ui: {}", request.getUi());
            return ResponseEntity.status(530).body(new ResponseWrapper("Invalid Login"));
        }

        logger.info("PICS user found - akPost: {}, ui: {}", internalPicsUserByUi.getAkPost(), request.getUi());

        String token;
        try {
            token = JwtUtil.generateTokenForDp(String.valueOf(internalPicsUserByUi.getAkPost()), "P", request.getUi());
            logger.info("DP token generated successfully for PICS user ui: {}", request.getUi());
        } catch (Exception e) {
            logger.error("Failed to generate DP token for PICS ui {}: {}", request.getUi(), e);
            return ResponseEntity.status(500).body(new ResponseWrapper("Failed to generate token"));
        }

        // Secure token cookie - JS cannot read
        val cookie =
                ResponseCookie.from("dp_token", token).maxAge(5 * 3600)
                        .path("/")
                        .httpOnly(true)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();

        // Flag cookie - JS can read (no sensitive data)
        val flagCookie =
                ResponseCookie.from("dp_logged_in", "true").maxAge(5 * 3600)
                        .path("/")
                        .httpOnly(false)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();

        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
        response.addHeader(HttpHeaders.SET_COOKIE, flagCookie.toString());
        logger.info("Cookies set - dp_token (httpOnly), dp_logged_in for ui: {}", request.getUi());

        // Return non-sensitive info in response body
        Map<String, Object> responseData = new HashMap<>();
        responseData.put("loginType", "P");
        responseData.put("ui", request.getUi());

        logger.info("========== Generate DP Token for PICS Completed Successfully ==========");
        return ResponseEntity.ok(new ResponseWrapper(responseData));
    }
    @PostMapping(path="/api/v1/internal/authorization/user-info")
    public ResponseEntity<ResponseWrapper> getInternalUserInfo(HttpServletRequest request,
                                                               @CookieValue(name = "access_token", required = false) String accessToken,
                                                                @RequestBody(required = false) GenerateDPTokenRequest body,
                                                               HttpServletResponse response) {

        logger.info("========== Get Internal User Info Started ========== {}", body);


        logger.info("Processing access token for user info retrieval");

        String accId = null;
        String ui = null;
        String loginType = null;
        if (StringUtils.isBlank(accessToken)) {
            logger.warn("Get user info attempted without access_token cookie");
            ui = body.getUi();
            logger.info("ui", ui);
//            return ResponseEntity.status(401).body(new ResponseWrapper("2.Unauthorized - No access token"));
        }
        Map<String, PrivilegeItem> privilegeMap;
        InternalNoPicsUser internalNoPicsUser;
        InternalPicsUser internalPicsUser;
        val userInfo = new InternalUserInfo();
        if (accessToken != null) {
            try {
                accId = JwtUtil.getUsernameFromToken(accessToken);
                logger.info("Extracted accId from token: {}", accId);
                val claims = JwtUtil.getAllClaimsFromToken(accessToken);
                if (claims == null) {
                    logger.error("Failed to extract claims from token - claims is null");
                    return ResponseEntity.status(401).body(new ResponseWrapper("Invalid token - no claims"));
                }
                if (claims.get("ui") == null || claims.get("loginType") == null) {
                    logger.error("Token missing required claims - ui: {}, loginType: {}", claims.get("ui"), claims.get("loginType"));
                    return ResponseEntity.status(401).body(new ResponseWrapper("Invalid token - missing claims"));
                }
                ui = claims.get("ui").toString();
                loginType = claims.get("loginType").toString();
                logger.info("Extracted claims - ui: {}, loginType: {}", ui, loginType);
            } catch (IllegalArgumentException e) {
                logger.error("Unable to get JWT Token - IllegalArgumentException: {}", e);
                return ResponseEntity.status(401).body(new ResponseWrapper("Invalid token format"));
            } catch (ExpiredJwtException e) {
                logger.error("JWT Token has expired: {}", e);
                return ResponseEntity.status(401).body(new ResponseWrapper("Token expired"));
            } catch (SignatureException e) {
                logger.error("Invalid Token signature: {}", e);
                return ResponseEntity.status(401).body(new ResponseWrapper("Invalid token signature"));
            } catch (Exception e) {
                logger.error("Unexpected error parsing token: {}", e);
                return ResponseEntity.status(401).body(new ResponseWrapper("Token parsing failed"));
            }
            if (StringUtils.isBlank(accId) || StringUtils.isBlank(loginType) || StringUtils.isBlank(ui)) {
                logger.warn("Get user info failed - missing required token data: accId={}, loginType={}, ui={}", accId, loginType, ui);
                return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized - Invalid token data"));
            }
            logger.info("Loading user info for loginType: {}, accId: {}, ui: {}", loginType, accId, ui);


            try {
                switch (loginType) {
                    case "P":
                        logger.info("Processing PICS user - accId (akPost): {}", accId);
                        internalPicsUser = internalPicsUserService.findActiveUserByAkPost(Long.valueOf(accId));
                        if (internalPicsUser == null) {
                            logger.warn("PICS user not found for akPost: {}", accId);
                            return ResponseEntity.status(530).body(new ResponseWrapper("User not found"));
                        }
                        logger.info("PICS user found - loading privileges for akPost: {}", accId);
                        privilegeMap = internalUserService.findUserPrivilegesByAkPost(Long.valueOf(accId));
                        logger.info("Loaded {} privileges for PICS user", privilegeMap != null ? privilegeMap.size() : 0);
                        userInfo.setSecurityLevel(internalPicsUser.getSecurityLevel());
                        logger.info("PICS user security level: {}", internalPicsUser.getSecurityLevel());

                        logger.info("Loading posting info for akPost: {}", accId);
                        val posting = picsFdaPostingService.getPostingByAkPost(Long.valueOf(accId));
                        if (posting == null) {
                            logger.warn("No posting found for akPost: {}", accId);
                            userInfo.setPostingDesc("");
                        } else {
                            userInfo.setPostingDesc(posting.getPostingDesc());
                            logger.info("PICS user posting description: {}", posting.getPostingDesc());
                        }
                        break;
                    case "N":
                        logger.info("Processing Non-PICS user - ui: {}", ui);
                        internalNoPicsUser = internalUserService.getInternalNoPicsUserByUi(ui);
                        if (internalNoPicsUser == null) {
                            logger.warn("Non-PICS user not found for ui: {}", ui);
                            return ResponseEntity.status(530).body(new ResponseWrapper("User not found"));
                        }
                        logger.info("Non-PICS user found - loading privileges for ui: {}", ui);
                        privilegeMap = internalUserService.findNoPicsUserPrivilegesByUi(ui);
                        logger.info("Loaded {} privileges for Non-PICS user", privilegeMap != null ? privilegeMap.size() : 0);
                        userInfo.setSecurityLevel(internalNoPicsUser.getSecurityLevel());
                        logger.info("Non-PICS user security level: {}", internalNoPicsUser.getSecurityLevel());
                        userInfo.setPostingDesc(internalNoPicsUser.getPost());
                        logger.info("Non-PICS user posting description: {}", internalNoPicsUser.getPost());
                        break;
                    default:
                        logger.error("Invalid login type received: {}", loginType);
                        return ResponseEntity.status(401).body(new ResponseWrapper("Invalid login type"));
                }
            } catch (NumberFormatException e) {
                logger.error("Invalid accId format - cannot parse as Long: {}", accId);
                return ResponseEntity.status(401).body(new ResponseWrapper("Invalid account ID format"));
            } catch (Exception e) {
                logger.error("Error loading user info: {}", e);
                return ResponseEntity.status(500).body(new ResponseWrapper("Failed to load user info"));
            }

            userInfo.setPrivilegeMap(privilegeMap);
            try {
                userInfo.setAccId(Long.valueOf(accId));
            } catch (NumberFormatException e) {
                logger.error("Invalid accId format for setAccId: {}", accId);
                return ResponseEntity.status(401).body(new ResponseWrapper("Invalid account ID"));
            }
            userInfo.setAccUi(ui);
            userInfo.setLoginType(loginType);

            logger.info("User info loaded successfully - accId: {}, ui: {}, loginType: {}, privilegeCount: {}",
                    accId, ui, loginType, privilegeMap != null ? privilegeMap.size() : 0);
            logger.info("========== Get Internal User Info Completed Successfully ==========");

            val token = JwtUtil.generateTokenForDp(ui);

            val cookie =
                    ResponseCookie.from("access_token", token).maxAge(5 * 3600)
                            .path("/")
                            .httpOnly(true)
                            .sameSite("lax")
                            .secure(cookieSecure)
                            .build();
            response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
        }

        return SystemResponseHelper.ok("Get User Info Succeeded", userInfo);
    }

    @PostMapping(value = "/api/v1/internal/authorization/dp-login")
    public ResponseEntity<ResponseWrapper> loginForDP(
            @CookieValue(name = "dp_token", required = false) String dpToken,
            @RequestBody DpLoginRequest request,
            HttpServletResponse response) {

        logger.info("========== DP Login Process Started ==========");

        if(StringUtils.isBlank(dpToken)){
            logger.warn("DP Login attempted without dp_token cookie");
            return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized - No DP token"));
        }

        if(request == null){
            logger.warn("DP Login failed - request body is null");
            return ResponseEntity.status(400).body(new ResponseWrapper("Bad Request - Missing request body"));
        }

        logger.info("DP Login request received - caseRef: {}, akPost: {}", request.getCaseRef(), request.getAkPost());

        if(StringUtils.isBlank(request.getCaseRef())){
            logger.warn("DP Login failed - case reference is blank");
            return ResponseEntity.status(530).body(new ResponseWrapper("Please input Case Reference"));
        }

        String akPost = request.getAkPost();
        logger.info("DP Login processing - akPost from request: {}", akPost);

        String ui = null;
        String loginType = null;
        try {
            ui = JwtUtil.getUsernameFromDpToken(dpToken);
            loginType = JwtUtil.getLoginTypeFromDpToken(dpToken);
            logger.info("Extracted from DP token - ui: {}, loginType: {}", ui, loginType);
        } catch (Exception e) {
            logger.error("Failed to parse dp_token: {}", e);
            return ResponseEntity.status(401).body(new ResponseWrapper("Invalid DP token"));
        }

        if(StringUtils.isBlank(ui) || StringUtils.isBlank(loginType)){
            logger.warn("DP Login failed - ui or loginType is blank after token parsing: ui={}, loginType={}", ui, loginType);
            return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized"));
        }

        String token = null;
        logger.info("Processing DP login for loginType: {}", loginType);

        switch (loginType){
            case "PICS":
                logger.info("Processing PICS user login - akPost: {}, ui: {}", akPost, ui);
                if(StringUtils.isBlank(akPost)){
                    logger.warn("PICS login failed - akPost is blank");
                    return ResponseEntity.status(400).body(new ResponseWrapper("Missing akPost for PICS login"));
                }

                logger.info("Validating active posting for akPost: {}, ui: {}", akPost, ui);
                val postingList = picsPostHistoryService.findActivePostingByUiAkPost(akPost, ui);
                if(CollectionUtils.isEmpty(postingList)){
                    logger.warn("PICS login failed - no active posting found for akPost: {}, ui: {}", akPost, ui);
                    return ResponseEntity.status(530).body(new ResponseWrapper("Invalid Login"));
                }
                logger.info("Active posting validated - found {} postings for akPost: {}", postingList.size(), akPost);

                logger.info("Updating case reference for akPost: {} with caseRef: {}", akPost, request.getCaseRef());
                try {
                    internalPicsUserService.updateCaseRefByAkPost(akPost, request.getCaseRef());
                    logger.info("Case reference updated successfully for akPost: {}", akPost);
                } catch (Exception e) {
                    logger.error("Failed to update case reference for akPost {}: {}", akPost, e);
                    return ResponseEntity.status(500).body(new ResponseWrapper("Failed to update case reference"));
                }

                logger.info("Generating internal token for PICS user - akPost: {}, ui: {}", akPost, ui);
                try {
                    token = JwtUtil.generateTokenForInternal(akPost, ui, "P");
                    logger.info("Internal token generated successfully for PICS user");
                } catch (Exception e) {
                    logger.error("Failed to generate internal token for PICS user: {}", e);
                    return ResponseEntity.status(500).body(new ResponseWrapper("Failed to generate token"));
                }
                break;
            default:
                logger.error("Invalid login type received: {}", loginType);
                return ResponseEntity.status(401).body(new ResponseWrapper("Invalid login type"));
        }

        if(token == null){
            logger.error("Token generation failed - token is null after processing");
            return ResponseEntity.status(401).body(new ResponseWrapper("Token generation failed"));
        }

        logger.info("Setting cookies for successful DP login");
        val cookie =
                ResponseCookie.from("access_token", token).maxAge(12 * 3600)
                        .path("/")
                        .httpOnly(true)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();

        val deleteCookie =
                ResponseCookie.from("dp_token", "")
                        .path("/")
                        .maxAge(0)
                        .httpOnly(true)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();

        val deleteLoggedInCookie =
                ResponseCookie.from("dp_logged_in", "")
                        .path("/")
                        .maxAge(0)
                        .httpOnly(false)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();

        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
        response.addHeader(HttpHeaders.SET_COOKIE, deleteCookie.toString());
        response.addHeader(HttpHeaders.SET_COOKIE, deleteLoggedInCookie.toString());
        logger.info("Cookies set - access_token created, dp_token deleted, dp_logged_in deleted");

        logger.info("DP Login successful for ui: {}, loginType: {}", ui, loginType);
        logger.info("========== DP Login Process Completed Successfully ==========");

        return ResponseEntity.ok(new ResponseWrapper("Login success"));
    }
    @PostMapping(value = "/api/v1/internal/authorization/non-pics-login")
    public ResponseEntity<ResponseWrapper> NonPicsLoginForDP(
            @CookieValue(name = "dp_token", required = false) String dpToken,
            @RequestBody NonPicsLoginRequest request,
            HttpServletResponse response) {

        logger.info("========== DP Login Process Started ==========");

        if(StringUtils.isBlank(dpToken)){
            logger.warn("DP Login attempted without dp_token cookie");
            return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized - No DP token"));
        }

        if(request == null){
            logger.warn("DP Login failed - request body is null");
            return ResponseEntity.status(400).body(new ResponseWrapper("Bad Request - Missing request body"));
        }

        Long noPicsUserId = request.getInternalNoPicsUserId();
        logger.info("DP Login processing - id from request: {}", noPicsUserId);

        String ui = null;
        String loginType = null;
        try {
            ui = JwtUtil.getUsernameFromDpToken(dpToken);
            loginType = JwtUtil.getLoginTypeFromDpToken(dpToken);
            logger.info("Extracted from DP token - ui: {}, loginType: {}", ui, loginType);
        } catch (Exception e) {
            logger.error("Failed to parse dp_token: {}", e);
            return ResponseEntity.status(401).body(new ResponseWrapper("Invalid DP token"));
        }

        if(StringUtils.isBlank(ui) || StringUtils.isBlank(loginType)){
            logger.warn("DP Login failed - ui or loginType is blank after token parsing: ui={}, loginType={}", ui, loginType);
            return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized"));
        }

        String token = null;
        logger.info("Processing DP login for loginType: {}", loginType);

        logger.info("Processing Non-PICS user login - ui: {}", ui);

        InternalNoPicsUser internalNoPicsUser = internalUserService.getInternalNoPicsUserByUi(ui);
        if(internalNoPicsUser == null){
            logger.warn("Non-PICS login failed - user not found for ui: {}", ui);
            return ResponseEntity.status(530).body(new ResponseWrapper("Invalid Login"));
        }
        logger.info("Non-PICS user found - id: {}, ui: {}", internalNoPicsUser.getId(), ui);

        logger.info("Looking up Non-PICS user record for case reference update - ui: {}", ui);
        InternalNoPicsUser userForUpdate = internalNoPicsUserService.findByUi(ui);
        if(userForUpdate == null){
            logger.error("Non-PICS user not found for case reference update - ui: {}", ui);
            return ResponseEntity.status(530).body(new ResponseWrapper("User not found for update"));
        }
        logger.info("Updating case reference for Non-PICS user id: {} with caseRef: {}", userForUpdate.getId(), request.getCaseRef());
        try {
            internalNoPicsUserService.updateCaseReferenceByNonPicsUserId(userForUpdate.getId(), request.getCaseRef());
            logger.info("Case reference updated successfully for Non-PICS user id: {}", userForUpdate.getId());
        } catch (Exception e) {
            logger.error("Failed to update case reference for Non-PICS user id {}: {}", userForUpdate.getId(), e);
            return ResponseEntity.status(500).body(new ResponseWrapper("Failed to update case reference"));
        }
        logger.info("Generating internal token for Non-PICS user - id: {}, ui: {}", internalNoPicsUser.getId(), ui);
        try {
            token = JwtUtil.generateTokenForInternal(String.valueOf(internalNoPicsUser.getId()), ui, "N");
            logger.info("Internal token generated successfully for Non-PICS user");
        } catch (Exception e) {
            logger.error("Failed to generate internal token for Non-PICS user: {}", e);
            return ResponseEntity.status(500).body(new ResponseWrapper("Failed to generate token"));
        }
        if(token == null){
            logger.error("Token generation failed - token is null after processing");
            return ResponseEntity.status(401).body(new ResponseWrapper("Token generation failed"));
        }

        logger.info("Setting cookies for successful DP login");
        val cookie =
                ResponseCookie.from("access_token", token).maxAge(12 * 3600)
                        .path("/")
                        .httpOnly(true)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();

        val deleteCookie =
                ResponseCookie.from("dp_token", "")
                        .path("/")
                        .maxAge(0)
                        .httpOnly(true)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();

        val deleteLoggedInCookie =
                ResponseCookie.from("dp_logged_in", "")
                        .path("/")
                        .maxAge(0)
                        .httpOnly(false)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();

        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
        response.addHeader(HttpHeaders.SET_COOKIE, deleteCookie.toString());
        response.addHeader(HttpHeaders.SET_COOKIE, deleteLoggedInCookie.toString());
        logger.info("Cookies set - access_token created, dp_token deleted, dp_logged_in deleted");

        logger.info("DP Login successful for ui: {}, loginType: {}", ui, loginType);
        logger.info("========== DP Login Process Completed Successfully ==========");

        return ResponseEntity.ok(new ResponseWrapper("Login success"));
    }
}
