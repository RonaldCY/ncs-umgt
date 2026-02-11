package org.hkp.streams2.base.controller;

import com.alibaba.fastjson2.JSONObject;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.SignatureException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.val;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.audit.AuditLoginType;
import org.hkp.streams2.base.audit.AuditTrailApi;
import org.hkp.streams2.base.dao.pics_fda_posting.PostingWrapper;
import org.hkp.streams2.base.dto.internal_pics_user.PrivilegeItem;
import org.hkp.streams2.base.dto.internal_pics_user.search.InternalUserInfo;
import org.hkp.streams2.base.dto.login.DpLoginRequest;
import org.hkp.streams2.base.dto.login.GenerateDPTokenRequest;
import org.hkp.streams2.base.dto.login.NonPicsLoginRequest;
import org.hkp.streams2.base.dto.pics_post_history.PicsFdaPostHistoryDisplay;
import org.hkp.streams2.base.feign.UserManagementServiceClient;
import org.hkp.streams2.base.model.InternalNoPicsUser;
import org.hkp.streams2.base.model.InternalPicsUser;
import org.hkp.streams2.base.response.ResponseWrapper;
import org.hkp.streams2.base.response.SystemResponseHelper;
import org.hkp.streams2.base.service.*;
import org.hkp.streams2.base.util.HostHolder;
import org.hkp.streams2.base.util.JwtUtil;
import org.infinispan.client.hotrod.RemoteCacheManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;

@RestController
@RequestMapping("internal-usr-mgmt-svc")
public class LoginController {

    private final Logger logger = LogManager.getLogger(LoginController.class);

    @Autowired
    private PicsFdaPostHistoryService picsPostHistoryService;

    @Value("#{new Boolean('${cookie.secure}')}")
    private Boolean cookieSecure;

    @Autowired
    private InternalPicsUserService internalPicsUserService;

    @Autowired
    private PicsFdaPostingService picsFdaPostingService;

    @Autowired
    private InternalUserService internalUserService;

    @Autowired
    private SysMailService sysMailService;
    @Autowired
    private AuditTrailApi auditTrailApi;
    @Autowired
    private UserManagementServiceClient userManagementServiceClient;
    @Value("${dp-service.url}")
    private String dpServiceUrl;
    @Autowired
    private HostHolder hostHolder;
    @Value("${dp.app.id}")
    private String dpAppId;
    // Helper method to build JSON body for Feign client
    private JSONObject buildResponseBody(String message, Object result) {
        JSONObject body = new JSONObject();
        body.put("message", message);
        body.put("result", result);
        return body;
    }

    // Helper method to build JSON body for error responses
    private JSONObject buildErrorBody(String message) {
        JSONObject body = new JSONObject();
        body.put("message", message);
        body.put("result", null);
        return body;
    }

    // Helper method to sanitize UI by extracting substring from position 1
    private String sanitizeUi(String ui) {
        if(StringUtils.isBlank(ui)) {
            return "";
        }
        if(ui.length() <= 1) {
            return ui;
        }
        return ui.substring(1);
    }

    @PostMapping(value = "/api/v1/internal/authorization/logout")
    public ResponseEntity<ResponseWrapper> internalAuthorizationLogout(
            HttpServletRequest httpServletRequest,
            @CookieValue("access_token") String accessToken,
            HttpServletResponse response) throws Exception {

        logger.info("========== API Request: /api/v1/internal/authorization/logout ==========");
        logger.info("Request Method: POST");
        logger.info("Client IP: {}", httpServletRequest.getRemoteAddr());
        logger.info("X-Forwarded-For: {}", httpServletRequest.getHeader("X-Forwarded-For"));
        logger.info("Access Token {}", accessToken);

        var accId = JwtUtil.getUsernameFromToken(accessToken);

        val claims = JwtUtil.getAllClaimsFromToken(accessToken);

        val loginType = claims.get("loginType").toString();

        logger.info("Extracted accId from token: {}", accId);

        HttpHeaders requestHeaders = resetRequestHeader(httpServletRequest);
        String apiPath = "/api/v1/internal/authorization/logout";

        if(StringUtils.isBlank(accId)){
            logger.warn("Logout failed - accId is blank");
            ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
            logger.info("Response Status: {}, Message: Not Found", errorResponse.getStatusCode());
            return errorResponse;
        }

        auditTrailApi.simpleLog(
                AuditTrailApi.AuditContext.simpleLogBuilder(
                        AuditLoginType.fromValue(loginType),
                        accId,
                        "",
                        "Login Out",
                        "Login Out",
                        "User Login Out"
                ).build(), accId
        );
        val deleteCookie =
                ResponseCookie.from("access_token", null)
                        .path("/")
                        .httpOnly(true)
                        .sameSite("lax")
                        .maxAge(0)
                        .secure(cookieSecure)
                        .build();

        response.addHeader(HttpHeaders.SET_COOKIE, deleteCookie.toString());
        logger.info("Cookie deleted for accId: {}", accId);

        JSONObject body = buildResponseBody("logout successfully", null);
        ResponseEntity<ResponseWrapper> successResponse = SystemResponseHelper.ok("logout successfully", null);
        logger.info("Response Status: {}, Message: logout successfully", successResponse.getStatusCode());
        logger.info("========== API Response Sent ==========");
        return successResponse;
    }

    @GetMapping(value = "/api/v1/internal/authorization/postings")
    public ResponseEntity<ResponseWrapper> internalAuthorizationGetPostings(
            HttpServletRequest httpServletRequest,
            @RequestParam(value = "dpToken",required = false) String dpToken,
            @CookieValue("dp_token") String dp_token,
            HttpServletResponse response) throws Exception {

        logger.info("========== API Request: /api/v1/internal/authorization/postings ==========");
        logger.info("Request Method: GET");
        logger.info("Client IP: {}", httpServletRequest.getRemoteAddr());
        logger.info("X-Forwarded-For: {}", httpServletRequest.getHeader("X-Forwarded-For"));
        logger.info("DP Token {}", dpToken);
        logger.info("DP dp_token {}", dp_token);

        if(StringUtils.isBlank(dpToken) && StringUtils.isBlank(dp_token)){
            logger.warn("Request failed - dpToken is blank");
            ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
            logger.info("Response Status: {}, Message: Not Found", errorResponse.getStatusCode());
            return errorResponse;
        }

        // Extract and validate UI from DP token
        var uiFromToken = JwtUtil.getUsernameFromDpToken(dp_token);
        logger.info("Extracted UI from DP token: {}", uiFromToken);

        if(StringUtils.isBlank(uiFromToken)){
            logger.warn("Request failed - UI extracted from DP token is blank");
            ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
            logger.info("Response Status: {}, Message: Not Found", errorResponse.getStatusCode());
            return errorResponse;
        }

        Map<String, String> queryParams = new HashMap<>();
        String clientIP = httpServletRequest.getHeader("X-Forwarded-For");
        if (clientIP != null && !clientIP.isEmpty()) {
            clientIP = clientIP.split(",")[0].trim();
        } else {
            clientIP = httpServletRequest.getRemoteAddr();
        }
        queryParams.put("ClientIP", clientIP);
        queryParams.put("AppID", dpAppId);
        String encoded = URLEncoder.encode(StringUtils.isNotBlank(dpToken)?dpToken:dp_token, StandardCharsets.UTF_8);
        queryParams.put("DPToken", encoded);
        logger.info("Query params for DP service - ClientIP: {}, AppID: {} , DPToken: {},dp_token: {}", queryParams.get("ClientIP"), dpAppId,dpToken,dp_token);

        JSONObject jsonResult = null;
        String cn = null;
        List<String> akPostList = new ArrayList<>();
        List<PicsFdaPostHistoryDisplay> postingList = new ArrayList<>();
        if (StringUtils.isNotBlank(dpToken)) {
            var result = userManagementServiceClient.getRequestForUserManagementWithGet(resetRequestHeader(httpServletRequest), "", queryParams);

            if(result == null || result.getBody() == null){
                logger.warn("No result from user management service");
                ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
                logger.info("Response Status: {}, Message: Not Found", errorResponse.getStatusCode());
                return errorResponse;
            }
            logger.debug("dp result :{}",result);
            Object body = result.getBody();
            if (body instanceof String) {
                jsonResult = JSONObject.parseObject((String) body);
            } else if (body instanceof Map) {
                jsonResult = new JSONObject((Map<String, Object>) body);
            } else if (body instanceof Integer){
                if((Integer) body == -2){
                    queryParams.put("ClientIP", clientIP);
                    queryParams.put("AppID", "STREAMS2_CED");
                    String encodedDp = URLEncoder.encode(StringUtils.isNotBlank(dpToken)?dpToken:dp_token, StandardCharsets.UTF_8);
                    queryParams.put("DPToken", encodedDp);
                    result = userManagementServiceClient.getRequestForUserManagementWithGet(resetRequestHeader(httpServletRequest), "", queryParams);
                    Object nonPicsBody = result.getBody();
                    if (nonPicsBody instanceof String) {
                        jsonResult = JSONObject.parseObject((String) nonPicsBody);
                    } else if (nonPicsBody instanceof Map) {
                        jsonResult = new JSONObject((Map<String, Object>) nonPicsBody);
                    } else {
                            logger.error("Unexpected response body type: {}", nonPicsBody.getClass().getName());
                            return SystemResponseHelper.notFound();
                    }
                }
            }

            else {
                logger.error("Unexpected response body type: {}", body.getClass().getName());
                return SystemResponseHelper.notFound();
            }

            if(jsonResult == null){
                logger.warn("Failed to parse JSON result");
                ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
                logger.info("Response Status: {}, Message: Not Found", errorResponse.getStatusCode());
                return errorResponse;
            }

            // Validate cn from DP service matches UI in token
            cn = jsonResult.getString("cn");
            logger.debug("cn: {}",cn);
            akPostList = jsonResult.getList("DPSSOPOSTCODE", String.class);
            logger.info("AkPostList from DP service: {}", akPostList);
            postingList = picsPostHistoryService.findActivePostingByAkPostList(akPostList);
        }else{
            postingList = picsPostHistoryService.findActivePostingByUi(uiFromToken);
        }


        logger.info("Found {} active postings", postingList != null ? postingList.size() : 0);

        InternalNoPicsUser internalUser = null;
        logger.debug("dpToken: {}, postingList:{}", dpToken,postingList);
        if(CollectionUtils.isEmpty(postingList)){
            internalUser = internalUserService.getInternalNoPicsUserByUi(StringUtils.isNotBlank(cn)?cn:uiFromToken);
            logger.info("Internal non-PICS user found: {}", internalUser != null);
            return SystemResponseHelper.ok("Get Active Posting Successfully", new PostingWrapper("NONPICS", null, internalUser));
        }

        if(CollectionUtils.isEmpty(postingList) && internalUser == null){
            logger.warn("No postings and no internal user found");
            ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
            logger.info("Response Status: {}, Message: Not Found", errorResponse.getStatusCode());
            return errorResponse;
        }

        auditTrailApi.simpleLog(AuditTrailApi.AuditContext.simpleLogBuilder(
                internalUser != null ? AuditLoginType.NON_PICS : AuditLoginType.PICS,
                String.valueOf(internalUser != null ? internalUser.getId():postingList.get(0).getAkPost()),
                "",
                "Get User Active Posting",
                "Search",
                "Get User Active Posting Successfully"
        ).build(), StringUtils.isNotBlank(cn)?cn:uiFromToken);

        if(!CollectionUtils.isEmpty(postingList)){
            PostingWrapper postingWrapper = new PostingWrapper("P", postingList, null);
            logger.info("Returning PICS posting wrapper with {} postings", postingList.size());
            ResponseEntity<ResponseWrapper> successResponse = SystemResponseHelper.ok("Get User Info Succeeded", postingWrapper);
            logger.info("Response Status: {}, Message: Get User Info Succeeded", successResponse.getStatusCode());
            logger.info("========== API Response Sent ==========");
            return successResponse;
        }else{
            PostingWrapper postingWrapper = new PostingWrapper("N", null, internalUser);
            logger.info("Returning non-PICS posting wrapper for user ID: {}", internalUser.getId());
            ResponseEntity<ResponseWrapper> successResponse = SystemResponseHelper.ok("Get User Info Succeeded", postingWrapper);
            logger.info("Response Status: {}, Message: Get User Info Succeeded", successResponse.getStatusCode());
            logger.info("========== API Response Sent ==========");
            return successResponse;
        }
    }

    @PostMapping("/api/v1/internal/authorization/non-pics/dpToken/generate")
    public ResponseEntity<ResponseWrapper> internalAuthorizationNonPicsDpTokenGenerate(
            HttpServletRequest httpServletRequest,
            @RequestBody GenerateDPTokenRequest request,
            HttpServletResponse response){

        logger.info("========== API Request: /api/v1/internal/authorization/non-pics/dpToken/generate ==========");
        logger.info("Request Method: POST");
        logger.info("Client IP: {}", httpServletRequest.getRemoteAddr());
        logger.info("X-Forwarded-For: {}", httpServletRequest.getHeader("X-Forwarded-For"));
        logger.info("Request Body - UI: {}", request != null ? request.getUi() : "null");

        if(request == null || StringUtils.isBlank(request.getUi())){
            logger.warn("Request failed - request is null or UI is blank");
            ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
            logger.info("Response Status: {}, Message: Not Found", errorResponse.getStatusCode());
            return errorResponse;
        }

        String sanitizedUi = request.getUi();
        logger.info("Sanitized UI: {}", sanitizedUi);

        InternalNoPicsUser internalUser = internalUserService.getInternalNoPicsUserByUi(sanitizedUi);

        if(internalUser == null){
            logger.warn("No internal non-PICS user found for UI: {}", sanitizedUi);
            ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
            logger.info("Response Status: {}, Message: Not Found", errorResponse.getStatusCode());
            return errorResponse;
        }

        logger.info("Found internal user - ID: {}, Email: {}", internalUser.getId(), internalUser.getEmail());
        sysMailService.sendOtpForInternalNonPics(internalUser.getId(), internalUser.getEmail());
        logger.info("OTP sent to email: {}", internalUser.getEmail());

        logger.info("Generating DP token for UI: {}", sanitizedUi);
        val token = JwtUtil.generateTokenForDp(sanitizedUi);

        if(token == null){
            logger.error("Failed to generate DP token - token is null");
            ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
            logger.info("Response Status: {}, Message: Not Found", errorResponse.getStatusCode());
            return errorResponse;
        }

        logger.info("DP Token generated (first 30 chars): {}", token.length() > 30 ? token.substring(0, 30) + "..." : token);
        logger.info("DP Token full length: {}", token.length());

        String clientIP = httpServletRequest.getHeader("X-Forwarded-for");
        if (clientIP != null && !clientIP.isEmpty()) {
            clientIP = clientIP.split(",")[0].trim();
        }else {
            clientIP = httpServletRequest.getRemoteAddr();
        }
        logger.info("Resolved Client IP: {}", clientIP);

        val cookie =
                ResponseCookie.from("dp_token", token)
                        .path("/")
                        .httpOnly(true)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
        logger.info("DP token cookie set with maxAge: {} seconds", 5 * 3600);

        JSONObject body = new JSONObject();
        body.put("ClientIP", clientIP);
        body.put("AppID", dpAppId);
        body.put("DPToken",  URLEncoder.encode(token, StandardCharsets.UTF_8));
        logger.info("Response body - ClientIP: {}, AppID: {}, DPToken (encoded, first 30 chars): {}",
                    clientIP, dpAppId,
                    URLEncoder.encode(token, StandardCharsets.UTF_8).length() > 30 ?
                    URLEncoder.encode(token, StandardCharsets.UTF_8).substring(0, 30) + "..." :
                    URLEncoder.encode(token, StandardCharsets.UTF_8));
        auditTrailApi.simpleLog(AuditTrailApi.AuditContext.simpleLogBuilder(
                internalUser != null ? AuditLoginType.NON_PICS : AuditLoginType.PICS,
                request.getUi(),
                "",
                "Internal Login - Generate DP Token for ui",
                "Generate DP Token",
                "Internal Login - Generate DP Token for ui"
        ).build(), request.getUi());

        ResponseEntity<ResponseWrapper> successResponse = SystemResponseHelper.ok("GenerateNonPicsDPToken", body);
        logger.info("Response Status: {}, Message: GenerateNonPicsDPToken", successResponse.getStatusCode());
        logger.info("========== API Response Sent ==========");
        return successResponse;

    }
    @PostMapping("/api/v1/internal/authorization/pics/dpToken/generate")
    public ResponseEntity<ResponseWrapper> internalAuthorizationPicsDpTokenGenerate(
            HttpServletRequest httpServletRequest,
            @RequestBody GenerateDPTokenRequest request,
            HttpServletResponse response){

        logger.info("========== API Request: /api/v1/internal/authorization/pics/dpToken/generate ==========");
        logger.info("Request Method: POST");
        logger.info("Client IP: {}", httpServletRequest.getRemoteAddr());
        logger.info("X-Forwarded-For: {}", httpServletRequest.getHeader("X-Forwarded-For"));
        logger.info("Request Body - UI: {}", request != null ? request.getUi() : "null");

        HttpHeaders requestHeaders = resetRequestHeader(httpServletRequest);

        if(request == null || StringUtils.isBlank(request.getUi())){
            logger.warn("Request failed - request is null or UI is blank");
            ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
            logger.info("Response Status: {}, Message: Not Found", errorResponse.getStatusCode());
            return errorResponse;
        }

        String sanitizedUi = sanitizeUi(request.getUi());
        logger.info("Sanitized UI: {}", sanitizedUi);

        logger.info("Generating DP token for PICS UI: {}", sanitizedUi);
        val token = JwtUtil.generateTokenForDp(sanitizedUi);

        if(token == null){
            logger.error("Failed to generate DP token - token is null");
            ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
            logger.info("Response Status: {}, Message: Not Found", errorResponse.getStatusCode());
            return errorResponse;
        }

        logger.info("DP Token generated{}", token);
        logger.info("DP Token full length: {}", token.length());

        String clientIP = httpServletRequest.getHeader("X-Forwarded-For");
        if (clientIP != null && !clientIP.isEmpty()) {
            clientIP = clientIP.split(",")[0].trim();
        }else {
            clientIP = httpServletRequest.getRemoteAddr();
        }
        logger.info("Resolved Client IP: {}", clientIP);

        val cookie =
                ResponseCookie.from("dp_token", token)
                        .path("/")
                        .httpOnly(true)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
        logger.info("DP token cookie set with maxAge: {} seconds", 5 * 3600);

        JSONObject body = new JSONObject();
        body.put("ClientIP", clientIP);
        body.put("AppID", dpAppId);
        body.put("DPToken", URLEncoder.encode(token, StandardCharsets.UTF_8));
        logger.info("Response body - ClientIP: {}, AppID: {}, DPToken (encoded, first 30 chars): {}",
                    clientIP, dpAppId,
                    URLEncoder.encode(token, StandardCharsets.UTF_8).length() > 30 ?
                    URLEncoder.encode(token, StandardCharsets.UTF_8).substring(0, 30) + "..." :
                    URLEncoder.encode(token, StandardCharsets.UTF_8));

        ResponseEntity<ResponseWrapper> successResponse = SystemResponseHelper.ok("Generate Pics Token Success", body);
        logger.info("Response Status: {}, Message: Generate Pics Token Success", successResponse.getStatusCode());
        logger.info("========== API Response Sent ==========");
        return successResponse;
    }
    @PostMapping("/api/v1/internal/authorization/dpToken/generate/proxy")
    public ResponseEntity<ResponseWrapper> internalAuthorizationDpTokenGenerateProxy(
            HttpServletRequest httpServletRequest,
            @RequestBody GenerateDPTokenRequest request,
            HttpServletResponse response){

        logger.info("========== API Request: /api/v1/internal/authorization/dpToken/generate/proxy ==========");
        logger.info("Request Method: POST");
        logger.info("Client IP: {}", httpServletRequest.getRemoteAddr());
        logger.info("X-Forwarded-For: {}", httpServletRequest.getHeader("X-Forwarded-For"));
        logger.info("Request Body - UI: {}", request != null ? request.getUi() : "null");

        if(request == null || StringUtils.isBlank(request.getUi())){
            logger.warn("Request failed - request is null or UI is blank");
            ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
            logger.info("Response Status: {}, Message: Not Found", errorResponse.getStatusCode());
            return errorResponse;
        }


        String sanitizedUi = request.getUi();
        logger.info("Sanitized UI: {}", sanitizedUi);

        val postingList = picsPostHistoryService.findActivePostingByUi(sanitizedUi);
        logger.info("Found {} active postings for UI: {}", postingList != null ? postingList.size() : 0, sanitizedUi);

        InternalNoPicsUser internalUser = null;
        if(CollectionUtils.isEmpty(postingList)){
            logger.info("No PICS postings found, checking for non-PICS user");
            internalUser = internalUserService.getInternalNoPicsUserByUi(sanitizedUi);
            logger.info("Internal non-PICS user found: {}", internalUser != null);
        }

        if(internalUser != null){
            logger.info("Sending OTP for internal non-PICS user - ID: {}, Email: {}", internalUser.getId(), internalUser.getEmail());
            sysMailService.sendOtpForInternalNonPics(internalUser.getId(), internalUser.getEmail());
            logger.info("OTP sent successfully");
        }

        logger.info("Generating DP token for UI: {}", sanitizedUi);
        val token = JwtUtil.generateTokenForDp(sanitizedUi);

        if(token == null){
            logger.error("Failed to generate DP token - token is null");
            ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
            logger.info("Response Status: {}, Message: Not Found", errorResponse.getStatusCode());
            return errorResponse;
        }

        logger.info("DP Token generated{}",  token);
        logger.info("DP Token full length: {}", token.length());

        val cookie =
                ResponseCookie.from("dp_token", token)
                        .path("/")
                        .httpOnly(true)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
        logger.info("DP token cookie set with maxAge: {} seconds", 5 * 3600);

        Date now = new Date();
        StringBuffer sb = new StringBuffer();
        sb.append("Success");
        String logDetails = sb.toString();
        auditTrailApi.simpleLog(AuditTrailApi.AuditContext.simpleLogBuilder(
                internalUser != null ? AuditLoginType.NON_PICS : AuditLoginType.PICS,
                String.valueOf(internalUser != null ? internalUser.getId():request.getUi()),
                "",
                "Internal Login - Generate DP Token for ui",
                "Generate DP Token",
                "Internal Login - Generate DP Token for ui"
        ).build(), request.getUi());

        ResponseEntity<ResponseWrapper> successResponse = SystemResponseHelper.ok("Generate Token Succeeded", null);
        logger.info("Response Status: {}, Message: Generate Token Succeeded", successResponse.getStatusCode());
        logger.info("========== API Response Sent ==========");
        return successResponse;

    }

    @Autowired
    private RemoteCacheManager remoteCacheManager;


    @PostMapping(path="/api/v1/internal/authorization/user-info")
    public ResponseEntity<ResponseWrapper> internalAuthorizationUserInfo(HttpServletRequest httpServletRequest,
                                                                         @CookieValue("access_token") String assessToken){

        logger.info("========== API Request: /api/v1/internal/authorization/user-info ==========");
        logger.info("Request Method: POST");
        logger.info("Client IP: {}", httpServletRequest.getRemoteAddr());
        logger.info("X-Forwarded-For: {}", httpServletRequest.getHeader("X-Forwarded-For"));
        logger.info("Assess Token: {}", assessToken);

        HttpHeaders requestHeaders = resetRequestHeader(httpServletRequest);
        String apiPath = "/api/v1/internal/authorization/user-info";

        if(StringUtils.isBlank(assessToken)){
            logger.warn("Request failed - access token is blank");
            ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
            logger.info("Response Status: {}, Message: Not Found", errorResponse.getStatusCode());
            return errorResponse;
        }

        logger.info("Parsing access token to extract claims");

        final String requestTokenHeader = httpServletRequest.getHeader("Authorization");

        String accId = null;
        String ui = null;
        String loginType = null;

        try {
            accId = JwtUtil.getUsernameFromToken(assessToken);
            val claims = JwtUtil.getAllClaimsFromToken(assessToken);
            if(claims == null){
                logger.error("Claims object is null");
            }else{
                if(claims.get("ui") != null){
                    ui = claims.get("ui").toString();
                }
                if(claims.get("loginType") != null){
                    loginType = claims.get("loginType").toString();
                }
            }
            logger.info("Extracted from token - accId: {}, UI: {}, loginType: {}", accId, ui, loginType);
        } catch (IllegalArgumentException e) {
            logger.error("Unable to get JWT Token", e);
        } catch (ExpiredJwtException e) {
            logger.error("JWT Token has expired", e);
        } catch (SignatureException e) {
            logger.error("Invalid Token", e);
        }

        if(StringUtils.isBlank(accId) || StringUtils.isBlank(ui) || StringUtils.isBlank(loginType)){
            logger.warn("Request failed - missing required token claims (accId: {}, ui: {}, loginType: {})", accId, ui, loginType);
            ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
            logger.info("Response Status: {}, Message: Not Found", errorResponse.getStatusCode());
            return errorResponse;
        }

        logger.info("Loading user data and privileges for loginType: {}", loginType);

        Map<String, PrivilegeItem> privilegeMap = new HashMap<>();
        InternalNoPicsUser internalNoPicsUser = null;
        InternalPicsUser internalPicsUser = null;
        if("P".equals(loginType)){
            logger.info("Loading PICS user for akPost: {}", accId);
            //load PICS user
            internalPicsUser = internalPicsUserService.findActiveUserByAkPost(Long.valueOf(accId));
            privilegeMap = internalUserService.findUserPrivilegesByAkPost(Long.valueOf(accId));
            logger.info("PICS user loaded: {}, Privileges count: {}", internalPicsUser != null, privilegeMap.size());
        }else if("N".equals(loginType)){
            logger.info("Loading non-PICS user for UI: {}", ui);
            //load Non PICS user
            internalNoPicsUser = internalUserService.getInternalNoPicsUserByUi(ui);
            privilegeMap = internalUserService.findNoPicsUserPrivilegesByUi(ui);
            logger.info("Non-PICS user loaded: {}, Privileges count: {}", internalNoPicsUser != null, privilegeMap.size());
        }

        if(internalPicsUser == null && internalNoPicsUser == null){
            logger.warn("No user found for accId: {}, UI: {}, loginType: {}", accId, ui, loginType);
            ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
            logger.info("Response Status: {}, Message: Not Found", errorResponse.getStatusCode());
            return errorResponse;
        }

        val userInfo = new InternalUserInfo();
        if(internalPicsUser != null){
            userInfo.setSecurityLevel(internalPicsUser.getSecurityLevel());
            logger.info("Set security level from PICS user: {}", internalPicsUser.getSecurityLevel());
        }else {
            userInfo.setSecurityLevel(internalNoPicsUser.getSecurityLevel());
            logger.info("Set security level from non-PICS user: {}", internalNoPicsUser.getSecurityLevel());
        }

        if(internalPicsUser != null){
            val posting = picsFdaPostingService.getPostingByAkPost(Long.valueOf(accId));
            if(posting == null){
                logger.warn("No posting found for akPost: {}", accId);
                ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
                logger.info("Response Status: {}, Message: Not Found", errorResponse.getStatusCode());
                return errorResponse;
            }
            userInfo.setPostingDesc(posting.getPostingDesc());
            logger.info("Set posting description: {}", posting.getPostingDesc());
        }else{
            userInfo.setPostingDesc(internalNoPicsUser.getPost());
            logger.info("Set posting description: {}", internalNoPicsUser.getPost());
        }

        userInfo.setPrivilegeMap(privilegeMap);
        userInfo.setAccId(Long.valueOf(accId));
        userInfo.setAccUi(ui);
        userInfo.setLoginType(loginType);

        logger.info("User info assembled - AccId: {}, AccUi: {}, LoginType: {}, Privileges: {}",
                    userInfo.getAccId(), userInfo.getAccUi(), userInfo.getLoginType(), privilegeMap.size());
        auditTrailApi.simpleLog(AuditTrailApi.AuditContext.simpleLogBuilder(
                AuditLoginType.fromValue(loginType),
                accId,
                "",
                "Get User Info",
                "Search",
                "Get User Info Succeeded"
        ).build(), accId);

        ResponseEntity<ResponseWrapper> successResponse = SystemResponseHelper.ok("Get User Info Succeeded", userInfo);
        logger.info("Response Status: {}, Message: Get User Info Succeeded", successResponse.getStatusCode());
        logger.info("========== API Response Sent ==========");
        return successResponse;

    }

    @PostMapping(value = "/api/v1/internal/authorization/non-pics-login")
    public ResponseEntity<ResponseWrapper> internalAuthorizationNonPicsLogin(
            HttpServletRequest httpServletRequest,
            @CookieValue("dp_token") String dpToken,
            @RequestBody NonPicsLoginRequest request,
            HttpServletResponse response) throws Exception {

        logger.info("========== API Request: /api/v1/internal/authorization/non-pics-login ==========");
        logger.info("Request Method: POST");
        logger.info("Client IP: {}", httpServletRequest.getRemoteAddr());
        logger.info("X-Forwarded-For: {}", httpServletRequest.getHeader("X-Forwarded-For"));
        logger.info("DP Token  {}",dpToken);
        logger.info("Request Body - InternalNoPicsUserId: {}, CaseRef: {}, OTP: {}",
                    request != null ? request.getInternalNoPicsUserId() : "null",
                    request != null ? request.getCaseRef() : "null",
                    request != null && request.getOtp() != null ? "***" : "null");

        if(StringUtils.isBlank(dpToken)){
            logger.warn("Request failed - dpToken is blank");
            ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
            logger.info("Response Status: {}, Message: Not Found", errorResponse.getStatusCode());
            return errorResponse;
        }

        if(request == null){
            logger.warn("Request failed - request is null");
            ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
            logger.info("Response Status: {}, Message: Not Found", errorResponse.getStatusCode());
            return errorResponse;
        }

        Long internalNoPicsUserId = request.getInternalNoPicsUserId();

        if(internalNoPicsUserId == null){
            logger.warn("Request failed - internalNoPicsUserId is null");
            ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
            logger.info("Response Status: {}, Message: Not Found", errorResponse.getStatusCode());
            return errorResponse;
        }

        logger.info("Non-PICS login begins for userId: {}", internalNoPicsUserId);

        HttpHeaders requestHeaders = resetRequestHeader(httpServletRequest);
        String apiPath = "/api/v1/internal/authorization/non-pics-login";

        var ui = JwtUtil.getUsernameFromDpToken(dpToken);
        logger.info("Extracted UI from DP token: {}", ui);

        if(StringUtils.isBlank(ui)){
            logger.warn("Request failed - UI extracted from DP token is blank");
            ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
            logger.info("Response Status: {}, Message: Not Found", errorResponse.getStatusCode());
            return errorResponse;
        }

        String sanitizedUi = ui;
        val internalNoPicsUser = internalUserService.getInternalNoPicsUserByUi(sanitizedUi);

        if(internalNoPicsUser == null){
            logger.warn("No internal non-PICS user found for UI: {}", sanitizedUi);
            ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
            logger.info("Response Status: {}, Message: Not Found", errorResponse.getStatusCode());
            return errorResponse;
        }

        logger.info("Found internal non-PICS user - ID: {}, Email: {}", internalNoPicsUser.getId(), internalNoPicsUser.getEmail());

        // Validate that the provided internalNoPicsUserId matches the user found by UI
        if(!Objects.equals(internalNoPicsUser.getId(), internalNoPicsUserId)){
            logger.warn("Unauthorized - User ID mismatch. Token UI user ID: {}, Provided ID: {}", internalNoPicsUser.getId(), internalNoPicsUserId);
            ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
            logger.info("Response Status: {}, Message: Unauthorized - User ID mismatch", errorResponse.getStatusCode());
            return errorResponse;
        }

        logger.info("User ID validation passed - {} matches token UI user", internalNoPicsUserId);

        val currentTime = internalUserService.getCurrentTime();
        logger.info("Current time: {}, OTP expire time: {}", currentTime, internalNoPicsUser.getOneTimePwdExpireTime());

        if(!StringUtils.equals(internalNoPicsUser.getOneTimePwd(), request.getOtp()) ||
                currentTime.isAfter(internalNoPicsUser.getOneTimePwdExpireTime())
                ){
            logger.warn("OTP validation failed - Invalid or expired OTP");
            ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.ok("Invalid One-Time Password", buildErrorBody("Invalid One-Time Password"));
            logger.info("Response Status: {}, Message: Invalid One-Time Password", errorResponse.getStatusCode());
            return errorResponse;
        }

        logger.info("OTP validated successfully");
        internalUserService.updateCaseReferenceByNonPicsUserId(internalNoPicsUserId, request.getCaseRef(),"N");
        logger.info("Updated case reference for user ID: {}", internalNoPicsUserId);

        logger.info("Generating access token - accId: {}, UI: {}, loginType: N", internalNoPicsUserId, ui);
        val token = JwtUtil.generateTokenForInternal(String.valueOf(internalNoPicsUserId), ui, "N");

        if(token == null){
            logger.error("Failed to generate access token - token is null");
            ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
            logger.info("Response Status: {}, Message: Not Found", errorResponse.getStatusCode());
            return errorResponse;
        }

        logger.info("Access Token generated : {}", token);
        logger.info("Access Token full length: {}", token.length());

        val cookie =
                ResponseCookie.from("access_token", token)
                        .path("/")
                        .httpOnly(true)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();

        val deleteCookie =
                ResponseCookie.from("dp_token", null)
                        .path("/")
                        .httpOnly(true)
                        .maxAge(0)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();

        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
        response.addHeader(HttpHeaders.SET_COOKIE, deleteCookie.toString());
        logger.info("Access token cookie set with maxAge: {} seconds, DP token cookie deleted", 12 * 3600);

        Date now = new Date();
        StringBuffer sb = new StringBuffer();
        sb.append("Success");
        String logDetails = sb.toString();
//        auditLogMapper.insertAuditLog(new AuditLog(now, request.getAkPost(), ui,
//                Constant.AUDIT_TYPE_DESCRIPTION_ADM, Constant.AUDIT_ACTION_DESCRIPTION_LOGIN, "", logDetails));

        ResponseEntity<ResponseWrapper> successResponse = SystemResponseHelper.ok("Get User Info Succeeded", null);
        logger.info("Response Status: {}, Message: Get User Info Succeeded", successResponse.getStatusCode());
        logger.info("========== API Response Sent ==========");
        return successResponse;
    }


    @PostMapping(value = "/api/v1/internal/authorization/dp-login")
    public ResponseEntity<ResponseWrapper> internalAuthorizationDpLogin(
            HttpServletRequest httpServletRequest,
            @CookieValue(value = "dp_token", required = false) String dpToken,
            @RequestBody DpLoginRequest request,
            HttpServletResponse response) throws Exception {

        logger.info("========== API Request: /api/v1/internal/authorization/dp-login ==========");
        logger.info("Request Method: POST");
        logger.info("Client IP: {}", httpServletRequest.getRemoteAddr());
        logger.info("X-Forwarded-For: {}", httpServletRequest.getHeader("X-Forwarded-For"));
        logger.info("DP Token (first 20 chars): {}", dpToken != null && dpToken.length() > 20 ? dpToken.substring(0, 20) + "..." : dpToken);
        logger.info("Request Body - AkPost: {}, CaseRef: {}",
                    request != null ? request.getAkPost() : "null",
                    request != null ? request.getCaseRef() : "null");

        if(StringUtils.isBlank(dpToken)){
            val deleteCookie =
                    ResponseCookie.from("dp_token", null)
                            .path("/")
                            .httpOnly(true)
                            .maxAge(0)
                            .sameSite("lax")
                            .secure(cookieSecure)
                            .build();

            response.addHeader(HttpHeaders.SET_COOKIE, deleteCookie.toString());
            logger.warn("Request failed - dpToken is blank");
            ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
            logger.info("Response Status: {}, Message: Not Found", errorResponse.getStatusCode());
            return errorResponse;
        }

        if(request == null){
            logger.warn("Request failed - request is null");
            ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
            logger.info("Response Status: {}, Message: Not Found", errorResponse.getStatusCode());
            return errorResponse;
        }

        String akPost = request.getAkPost();
        logger.info("DP login begins for akPost: {}", akPost);

        if(StringUtils.isBlank(akPost)){
            logger.warn("Request failed - akPost is blank");
            ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
            logger.info("Response Status: {}, Message: Not Found", errorResponse.getStatusCode());
            return errorResponse;
        }

        var ui = JwtUtil.getUsernameFromDpToken(dpToken);
        logger.info("Extracted UI from DP token: {}", ui);

        if(StringUtils.isBlank(ui)){
            logger.warn("Request failed - UI extracted from DP token is blank");
            ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
            logger.info("Response Status: {}, Message: Not Found", errorResponse.getStatusCode());
            return errorResponse;
        }

        // Validate that the akPost belongs to the user's UI
        internalPicsUserService.updateCaseRefByAkPost(akPost, request.getCaseRef(),"P");
        logger.info("Updated case reference for akPost: {}", akPost);

        logger.info("Generating access token - akPost: {}, UI: {}, loginType: P", akPost, ui);
        val token = JwtUtil.generateTokenForInternal(akPost, ui, "P");

        if(token == null){
            logger.error("Failed to generate access token - token is null");
            ResponseEntity<ResponseWrapper> errorResponse = SystemResponseHelper.notFound();
            logger.info("Response Status: {}, Message: Not Found", errorResponse.getStatusCode());
            return errorResponse;
        }

        logger.info("Access Token generated : {}", token);
        logger.info("Access Token full length: {}", token.length());

        val cookie =
                ResponseCookie.from("access_token", token)
                        .path("/")
                        .httpOnly(true)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();

        val deleteCookie =
                ResponseCookie.from("dp_token", null)
                        .path("/")
                        .httpOnly(true)
                        .maxAge(0)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();

        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
        response.addHeader(HttpHeaders.SET_COOKIE, deleteCookie.toString());
        logger.info("Access token cookie set with maxAge: {} seconds, DP token cookie deleted", 12 * 3600);

        Date now = new Date();
        StringBuffer sb = new StringBuffer();
        sb.append("Success");
        String logDetails = sb.toString();
//        auditLogMapper.insertAuditLog(new AuditLog(now, request.getAkPost(), ui,
//                Constant.AUDIT_TYPE_DESCRIPTION_ADM, Constant.AUDIT_ACTION_DESCRIPTION_LOGIN, "", logDetails));

        ResponseEntity<ResponseWrapper> successResponse = SystemResponseHelper.ok("Login success", null);
        logger.info("Response Status: {}, Message: Login success", successResponse.getStatusCode());
        logger.info("========== API Response Sent ==========");
        return successResponse;
    }

    public HttpHeaders resetRequestHeader(HttpServletRequest request) {
        HttpHeaders requestHeaders = new HttpHeaders();
        requestHeaders.setContentType(MediaType.APPLICATION_JSON);
        Set<String> copiedHeaderNames = new HashSet<>();

        Enumeration<String> headerNames = request.getHeaderNames();
        while (headerNames.hasMoreElements()) {
            String key = (String) headerNames.nextElement();
            logger.info("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx");
            logger.info(key);
            String value = request.getHeader(key);
            if(!"Content-Length".equalsIgnoreCase(key) && !"accUi".equalsIgnoreCase(key) && !"accId".equalsIgnoreCase(key)) {
                requestHeaders.add(key, value);
                copiedHeaderNames.add(key.toLowerCase());
            }
        }

        if (hostHolder != null && hostHolder.getAccountProfile() != null) {
            val accountProfile = hostHolder.getAccountProfile();

            requestHeaders.add("accUi", accountProfile.getAccUi());
            requestHeaders.add("accId", String.valueOf(accountProfile.getAccId()));
//            requestHeaders.add("accName", "");
            requestHeaders.add("loginType", accountProfile.getLoginType());
        }
        return requestHeaders;
    }
}
