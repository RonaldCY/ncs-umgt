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
import org.hkp.streams2.base.dao.pics_fda_posting.PostingWrapper;
import org.hkp.streams2.base.dto.internal_pics_user.PrivilegeItem;
import org.hkp.streams2.base.dto.internal_pics_user.search.InternalUserInfo;
import org.hkp.streams2.base.dto.login.DpLoginRequest;
import org.hkp.streams2.base.dto.login.GenerateDPTokenRequest;
import org.hkp.streams2.base.dto.login.NonPicsLoginRequest;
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
import java.util.concurrent.TimeUnit;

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
    private UserManagementServiceClient userManagementServiceClient;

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

    @PostMapping(value = "/api/v1/internal/authorization/logout")
    public ResponseEntity<ResponseWrapper> logout(
            HttpServletRequest httpServletRequest,
            @CookieValue("access_token") String accessToken,
            HttpServletResponse response) throws Exception {

        logger.info("internal login begins");

        var accId = JwtUtil.getUsernameFromToken(accessToken);

        HttpHeaders requestHeaders = resetRequestHeader(httpServletRequest);
        String apiPath = "/api/v1/internal/authorization/logout";

        if(StringUtils.isBlank(accId)){
            JSONObject errorBody = buildErrorBody("Unauthorized");
//            return userManagementServiceClient.getRequestForUserManagementWithPost(errorBody, requestHeaders, apiPath);
        }

        val deleteCookie =
                ResponseCookie.from("access_token", null)
                        .path("/")
                        .maxAge(0)
                        .httpOnly(true)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();

        response.addHeader(HttpHeaders.SET_COOKIE, deleteCookie.toString());

        JSONObject body = buildResponseBody("logout successfully", null);
//        return userManagementServiceClient.getRequestForUserManagementWithPost(body, requestHeaders, apiPath);
        return SystemResponseHelper.ok("logout successfully", null);
    }

    @GetMapping(value = "/api/v1/internal/authorization/postings")
    public ResponseEntity<ResponseWrapper> getPostingsByDpToken(
            HttpServletRequest httpServletRequest,
            @CookieValue("dp_token") String dpToken,
            HttpServletResponse response) throws Exception {

        logger.info("internal login begins");

        var ui = JwtUtil.getUsernameFromDpToken(dpToken);

        HttpHeaders requestHeaders = resetRequestHeader(httpServletRequest);
        String apiPath = "/api/v1/internal/authorization/posting";

        if(StringUtils.isBlank(ui)){
            JSONObject errorBody = buildErrorBody("Unauthorized");
//            return userManagementServiceClient.getRequestForAuthorizationWithGet(requestHeaders, apiPath);
        }

        val postingList = picsPostHistoryService.findActivePostingByUi(ui.replaceAll("\\D", ""));

        InternalNoPicsUser internalUser = null;
        if(CollectionUtils.isEmpty(postingList)){
            internalUser = internalUserService.getInternalNoPicsUserByUi(ui.replaceAll("\\D", ""));
        }

        if(CollectionUtils.isEmpty(postingList) && internalUser == null){
            JSONObject errorBody = buildErrorBody("Invalid login");
//            return userManagementServiceClient.getRequestForUserManagementWithPost(errorBody, requestHeaders, apiPath);
        }

        /*Date now = new Date();
        StringBuffer sb = new StringBuffer();
        sb.append("Success");
        String logDetails = sb.toString();
        auditLogMapper.insertAuditLog(new AuditLog(now, "", ui,
                Constant.AUDIT_TYPE_DESCRIPTION_ADM, Constant.AUDIT_ACTION_DESCRIPTION_GET_POSTING_LIST, "", logDetails));*/

        if(!CollectionUtils.isEmpty(postingList)){
            PostingWrapper postingWrapper = new PostingWrapper("P", postingList, null);
//            JSONObject body = buildResponseBody("Get Active Posting Successfully", postingWrapper);
            return SystemResponseHelper.ok("Get User Info Succeeded",postingWrapper);
//            return userManagementServiceClient.getRequestForUserManagementWithPost(body, requestHeaders, apiPath);
        }else{
            PostingWrapper postingWrapper = new PostingWrapper("N", null, internalUser);
//            JSONObject body = buildResponseBody("Get Active Posting Successfully", postingWrapper);
            return SystemResponseHelper.ok("Get User Info Succeeded",postingWrapper);
//            return userManagementServiceClient.getRequestForUserManagementWithPost(body, requestHeaders, apiPath);
        }
    }

    @PostMapping("/api/v1/internal/authorization/non-pics/dpToken/generate")
    public ResponseEntity<Object> generateNonPicsDPToken(
            HttpServletRequest httpServletRequest,
            @RequestBody GenerateDPTokenRequest request){

        logger.info("----- Internal Login - Generate DP Token for non pics ui : %s -----".formatted(request.getUi()));

        HttpHeaders requestHeaders = resetRequestHeader(httpServletRequest);
        String apiPath = "/api/v1/internal/authorization/non-pics/dpToken/generate";

        if(StringUtils.isBlank(request.getUi())){
            JSONObject errorBody = buildErrorBody("Unauthorized");
            return userManagementServiceClient.getRequestForUserManagementWithPost(errorBody, requestHeaders, apiPath);
        }

//        val postingList = picsPostHistoryService.findActivePostingByUi(request.getUi());

        InternalNoPicsUser internalUser = null;
//        if(CollectionUtils.isEmpty(postingList)){
            internalUser = internalUserService.getInternalNoPicsUserByUi(request.getUi().replaceAll("\\D", ""));
//        }
//
//        if(CollectionUtils.isEmpty(postingList) && internalUser == null){
//            JSONObject errorBody = buildErrorBody("Invalid Login");
//            return userManagementServiceClient.getRequestForUserManagementWithPost(errorBody, requestHeaders, apiPath);
//        }

//        if(internalUser != null){
            sysMailService.sendOtpForInternalNonPics(internalUser.getId(), internalUser.getEmail());
//        }

        val token = JwtUtil.generateTokenForDp(request.getUi().replaceAll("\\D", ""));

        Date now = new Date();
        StringBuffer sb = new StringBuffer();
        sb.append("Success");
        String logDetails = sb.toString();
//        auditLogMapper.insertAuditLog(new AuditLog(now, "", ui,
//                Constant.AUDIT_TYPE_DESCRIPTION_ADM, Constant.AUDIT_ACTION_DESCRIPTION_GENERATE_DP_TOKEN, "", logDetails));

        String clientIP = httpServletRequest.getHeader("X-Forwarded-for");
        if (clientIP != null && !clientIP.isEmpty()) {
            clientIP = clientIP.split(",")[0].trim();
        }else {
            clientIP = httpServletRequest.getRemoteAddr();
        }
        JSONObject body = new JSONObject();
        body.put("ClientIP", clientIP);
        body.put("AppID", dpAppId);
        body.put("DPToken",  URLEncoder.encode(token, StandardCharsets.UTF_8));
        return userManagementServiceClient.getRequestForUserManagementWithPost(body, requestHeaders, apiPath);
    }
    @PostMapping("/api/v1/internal/authorization/pics/dpToken/generate")
    public ResponseEntity<ResponseWrapper> generateDPToken(
            HttpServletRequest httpServletRequest,
            @RequestBody GenerateDPTokenRequest request){

        logger.info("----- Internal Login - Generate DP Token for pics ui : %s -----".formatted(httpServletRequest));
        logger.info("----- Internal Login - GenerateDPTokenRequest : %s -----".formatted(request));
//        logger.info("----- Internal Login - Generate DP Token for pics ui : %s -----".formatted(request.getUi()));

        HttpHeaders requestHeaders = resetRequestHeader(httpServletRequest);
        String apiPath = "/api/v1/internal/authorization/pics/dpToken/generate";

        if(StringUtils.isBlank(request.getUi())){
            JSONObject errorBody = buildErrorBody("Unauthorized");
            return SystemResponseHelper.ok("Unauthorized", errorBody);
        }

        val postingList = picsPostHistoryService.findActivePostingByUi(request.getUi().replaceAll("\\D", ""));

        if(CollectionUtils.isEmpty(postingList)){
            JSONObject errorBody = buildErrorBody("Invalid Login");
            return SystemResponseHelper.ok("Invalid Login", errorBody);
        }

        val token = JwtUtil.generateTokenForDp(request.getUi().replaceAll("\\D", ""));

        Date now = new Date();
        StringBuffer sb = new StringBuffer();
        sb.append("Success");
        String logDetails = sb.toString();
//        auditLogMapper.insertAuditLog(new AuditLog(now, "", ui,
//                Constant.AUDIT_TYPE_DESCRIPTION_ADM, Constant.AUDIT_ACTION_DESCRIPTION_GENERATE_DP_TOKEN, "", logDetails));

//        JSONObject body = buildResponseBody("Generate Pics Token Success", token);
        logger.info("httpServletRequest headers: %s".formatted(httpServletRequest.getHeaderNames()));
        String clientIP = httpServletRequest.getHeader("X-Forwarded-For");
        if (clientIP != null && !clientIP.isEmpty()) {
            clientIP = clientIP.split(",")[0].trim();
        }else {
            clientIP = httpServletRequest.getRemoteAddr();
        }
        JSONObject body = new JSONObject();
        body.put("ClientIP", clientIP);
        body.put("AppID", dpAppId);
        body.put("DPToken", URLEncoder.encode(token, StandardCharsets.UTF_8));
        logger.info("body {}", body);
        logger.info("clientIP: {}", clientIP);
        logger.info("dpAppId: {}", dpAppId);
        logger.info("token: {}", token);
        logger.info("requestHeaders: {}", requestHeaders);

        return SystemResponseHelper.ok("Generate Pics Token Success", body);

    }
    @PostMapping("/api/v1/internal/authorization/dpToken/generate/proxy")
    public ResponseEntity<ResponseWrapper> generateDPTokenForLoginPage(
            HttpServletRequest httpServletRequest,
            @RequestBody GenerateDPTokenRequest request,
            HttpServletResponse response){

        logger.info("----- Internal Login - Generate DP Token for ui : %s -----".formatted(request.getUi()));

        HttpHeaders requestHeaders = resetRequestHeader(httpServletRequest);
        String apiPath = "/api/v1/internal/authorization/dpToken/generate/proxy";

        if(StringUtils.isBlank(request.getUi())){
            JSONObject errorBody = buildErrorBody("Unauthorized");
//            return userManagementServiceClient.getRequestForUserManagementWithPost(errorBody, requestHeaders, apiPath);
        }

        val postingList = picsPostHistoryService.findActivePostingByUi(request.getUi().replaceAll("\\D", ""));

        InternalNoPicsUser internalUser = null;
        if(CollectionUtils.isEmpty(postingList)){
            internalUser = internalUserService.getInternalNoPicsUserByUi(request.getUi().replaceAll("\\D", ""));
        }

        if(CollectionUtils.isEmpty(postingList) && internalUser == null){
            JSONObject errorBody = buildErrorBody("Invalid Login");
//            return userManagementServiceClient.getRequestForUserManagementWithPost(errorBody, requestHeaders, apiPath);
        }

        if(internalUser != null){
            sysMailService.sendOtpForInternalNonPics(internalUser.getId(), internalUser.getEmail());
        }

        val token = JwtUtil.generateTokenForDp(request.getUi().replaceAll("\\D", ""));

        val cookie =
                ResponseCookie.from("dp_token", token).maxAge(5 * 3600)
                        .path("/")
                        .httpOnly(true)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());

        Date now = new Date();
        StringBuffer sb = new StringBuffer();
        sb.append("Success");
        String logDetails = sb.toString();
//        auditLogMapper.insertAuditLog(new AuditLog(now, "", ui,
//                Constant.AUDIT_TYPE_DESCRIPTION_ADM, Constant.AUDIT_ACTION_DESCRIPTION_GENERATE_DP_TOKEN, "", logDetails));

//        JSONObject body = buildResponseBody("Generate Token Success", null);
        return SystemResponseHelper.ok("Generate Token Succeeded",null);
    }

    @Autowired
    private RemoteCacheManager remoteCacheManager;


    @PostMapping(path="/api/v1/internal/authorization/user-info")
    public ResponseEntity<ResponseWrapper> getInternalUserInfo(HttpServletRequest httpServletRequest, @CookieValue(name = "access_token") String accessToken){

        logger.info("---------- get User Info ---------");

        HttpHeaders requestHeaders = resetRequestHeader(httpServletRequest);
        String apiPath = "/api/v1/internal/authorization/user-info";

        if(StringUtils.isBlank(accessToken)){
            JSONObject errorBody = buildErrorBody("No Data is found");
            return SystemResponseHelper.notFound();
        }

        logger.info("after checking empty access token");

        final String requestTokenHeader = httpServletRequest.getHeader("Authorization");

        logger.debug("access token : xxxxxxxxxxxxxxxxxxxx : %s".formatted(accessToken));

        logger.info("access token : xxxxxxxxxxxxxxxxxxxx : %s".formatted(accessToken));

        // JWT Token is in the form "Bearer token". Remove Bearer word and get
        // only the Token

        String accId = null;
        String ui = null;
        String loginType = null;

        try {
            accId = JwtUtil.getUsernameFromToken(accessToken);
            val claims = JwtUtil.getAllClaimsFromToken(accessToken);
            ui = claims.get("ui").toString();
            loginType = claims.get("loginType").toString();
        } catch (IllegalArgumentException e) {
            logger.error("Unable to get JWT Token");
        } catch (ExpiredJwtException e) {
            logger.error("JWT Token has expired");
        } catch (SignatureException e) {
            logger.error("Invalid Token");
        }

        logger.info("after get tokenxxxxxxxxxxxxxxxxxxxxx");

        Map<String, PrivilegeItem> privilegeMap = new HashMap<>();
        InternalNoPicsUser internalNoPicsUser = null;
        InternalPicsUser internalPicsUser = null;
        if("P".equals(loginType)){
            //load PICS user
            internalPicsUser = internalPicsUserService.findActiveUserByAkPost(Long.valueOf(accId));
            privilegeMap = internalUserService.findUserPrivilegesByAkPost(Long.valueOf(accId));
        }else if("N".equals(loginType)){
            //load Non PICS user
            internalNoPicsUser = internalUserService.getInternalNoPicsUserByUi(ui.replaceAll("\\D", ""));
            privilegeMap = internalUserService.findNoPicsUserPrivilegesByUi(ui.replaceAll("\\D", ""));
        }

        val userInfo = new InternalUserInfo();
        if(internalPicsUser != null){
            userInfo.setSecurityLevel(internalPicsUser.getSecurityLevel());
        }else {
            userInfo.setSecurityLevel(internalNoPicsUser.getSecurityLevel());
        }

        if(internalPicsUser != null){
            val posting = picsFdaPostingService.getPostingByAkPost(Long.valueOf(accId));
            userInfo.setPostingDesc(posting.getPostingDesc());
        }else{
            userInfo.setPostingDesc(internalNoPicsUser.getPost());
        }

        userInfo.setPrivilegeMap(privilegeMap);
        userInfo.setAccId(Long.valueOf(accId));
        userInfo.setAccUi(ui.replaceAll("\\D", ""));
        userInfo.setLoginType(loginType);
        //Map<String, PrivilegeItem> privilegesMap = userService.getUserPrivilegesForInternal(Integer.parseInt(akPost));
        //userInfo.privilegesMap = privilegesMap;

        logger.info("after load privilegeMap");

//        JSONObject body = buildResponseBody( userInfo);
        return SystemResponseHelper.ok("Get User Info Succeeded",userInfo);
    }

    @PostMapping(value = "/api/v1/internal/authorization/non-pics-login")
    public ResponseEntity<ResponseWrapper> loginForNonPics(
            HttpServletRequest httpServletRequest,
            @CookieValue("dp_token") String dpToken,
            @RequestBody NonPicsLoginRequest request,
            HttpServletResponse response) throws Exception {

        Long internalNoPicsUserId = request.getInternalNoPicsUserId();

        logger.info("----Non PICS login begins---- akPost: %s".formatted(String.valueOf(internalNoPicsUserId)));

        HttpHeaders requestHeaders = resetRequestHeader(httpServletRequest);
        String apiPath = "/api/v1/internal/authorization/non-pics-login";

        var ui = JwtUtil.getUsernameFromDpToken(dpToken);
        if(StringUtils.isBlank(ui)){
            JSONObject errorBody = buildErrorBody("Unauthorized");
            return SystemResponseHelper.notFound();
//            return userManagementServiceClient.getRequestForUserManagementWithPost(errorBody, requestHeaders, apiPath);
        }

        val internalNoPicsUser = internalUserService.getInternalNoPicsUserByUi(ui.replaceAll("\\D", ""));

        if(!Objects.equals(internalNoPicsUser.getId(), internalNoPicsUserId)){
            JSONObject errorBody = buildErrorBody("Unauthorized");
            return SystemResponseHelper.notFound();
//            return userManagementServiceClient.getRequestForUserManagementWithPost(errorBody, requestHeaders, apiPath);
        }

        val currentTime = internalUserService.getCurrentTime();

        if(!StringUtils.equals(internalNoPicsUser.getOneTimePwd(), request.getOtp()) ||
                currentTime.isAfter(internalNoPicsUser.getOneTimePwdExpireTime())
                ){
            JSONObject errorBody = buildErrorBody("Invalid One-Time Password");
//            return SystemResponseHelper.notFound();
//            return userManagementServiceClient.getRequestForUserManagementWithPost(errorBody, requestHeaders, apiPath);
        }

        internalUserService.updateCaseReferenceByNonPicsUserId(internalNoPicsUserId, request.getCaseRef());

        val token = JwtUtil.generateTokenForInternal(String.valueOf(internalNoPicsUserId), ui, "N");

        val cookie =
                ResponseCookie.from("access_token", token).maxAge(12 * 3600)
                        .path("/")
                        .httpOnly(true)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();

        val deleteCookie =
                ResponseCookie.from("dp_token", null)
                        .path("/")
                        .maxAge(0)
                        .httpOnly(true)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();

        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
        response.addHeader(HttpHeaders.SET_COOKIE, deleteCookie.toString());

        Date now = new Date();
        StringBuffer sb = new StringBuffer();
        sb.append("Success");
        String logDetails = sb.toString();
//        auditLogMapper.insertAuditLog(new AuditLog(now, request.getAkPost(), ui,
//                Constant.AUDIT_TYPE_DESCRIPTION_ADM, Constant.AUDIT_ACTION_DESCRIPTION_LOGIN, "", logDetails));

//        JSONObject body = buildResponseBody("Login success", null);
        return SystemResponseHelper.ok("Get User Info Succeeded",null);
    }


    @PostMapping(value = "/api/v1/internal/authorization/dp-login")
    public ResponseEntity<ResponseWrapper> loginForDP(
            HttpServletRequest httpServletRequest,
            @CookieValue("dp_token") String dpToken,
            @RequestBody DpLoginRequest request,
            HttpServletResponse response) throws Exception {

        String akPost = request.getAkPost();

        logger.info("----DP login begins---- akPost: %s".formatted(akPost));

        HttpHeaders requestHeaders = resetRequestHeader(httpServletRequest);
        String apiPath = "/api/v1/internal/authorization/dp-login";

        var ui = JwtUtil.getUsernameFromDpToken(dpToken);
        if(StringUtils.isBlank(ui)){
            JSONObject errorBody = buildErrorBody("Unauthorized");
//            return userManagementServiceClient.getRequestForUserManagementWithPost(errorBody, requestHeaders, apiPath);
        }

        val postingList = picsPostHistoryService.findActivePostingByUiAkPost(akPost, ui.replaceAll("\\D", ""));

        if(CollectionUtils.isEmpty(postingList)){
            JSONObject errorBody = buildErrorBody("Invalid Login");
//            return userManagementServiceClient.getRequestForUserManagementWithPost(errorBody, requestHeaders, apiPath);
        }

        if(StringUtils.isBlank(request.getCaseRef())){
            JSONObject errorBody = buildErrorBody("Please input Case Reference");
//            return userManagementServiceClient.getRequestForUserManagementWithPost(errorBody, requestHeaders, apiPath);
        }

        internalPicsUserService.updateCaseRefByAkPost(akPost, request.getCaseRef());

        val token = JwtUtil.generateTokenForInternal(akPost, ui, "P");

        val cookie =
                ResponseCookie.from("access_token", token).maxAge(12 * 3600)
                        .path("/")
                        .httpOnly(true)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();

        val deleteCookie =
                ResponseCookie.from("dp_token", null)
                        .path("/")
                        .maxAge(0)
                        .httpOnly(true)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();

        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
        response.addHeader(HttpHeaders.SET_COOKIE, deleteCookie.toString());

        Date now = new Date();
        StringBuffer sb = new StringBuffer();
        sb.append("Success");
        String logDetails = sb.toString();
//        auditLogMapper.insertAuditLog(new AuditLog(now, request.getAkPost(), ui,
//                Constant.AUDIT_TYPE_DESCRIPTION_ADM, Constant.AUDIT_ACTION_DESCRIPTION_LOGIN, "", logDetails));

//        JSONObject body = buildResponseBody("Login success", null);
        return SystemResponseHelper.ok("Login success", null);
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
