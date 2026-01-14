package org.hkp.streams2.base.controller;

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

    @PostMapping(value = "/api/v1/internal/authorization/logout")
    public ResponseEntity<ResponseWrapper> logout(
            @CookieValue("access_token") String accessToken,
            HttpServletResponse response,
            @RequestHeader(value="loginType") String loginType) throws Exception {

        logger.info("internal login begins");

        var accId = JwtUtil.getUsernameFromToken(accessToken);

        if(StringUtils.isBlank(accId)){
            return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized"));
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
                        .maxAge(0)
                        .httpOnly(true)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();

        response.addHeader(HttpHeaders.SET_COOKIE, deleteCookie.toString());

        return SystemResponseHelper.ok("logout successfully", null);
    }

    @GetMapping(value = "/api/v1/internal/authorization/postings")
    public ResponseEntity<ResponseWrapper> getPostingsByDpToken(
            @CookieValue("dp_token") String dpToken,
            HttpServletResponse response) throws Exception {

        logger.info("internal login begins");

        var ui = JwtUtil.getUsernameFromDpToken(dpToken);

        if(StringUtils.isBlank(ui)){
            return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized"));
        }

        val postingList = picsPostHistoryService.findActivePostingByUi(ui);

        InternalNoPicsUser internalUser = null;
        if(CollectionUtils.isEmpty(postingList)){
            internalUser = internalUserService.getInternalNoPicsUserByUi(ui);
        }

        if(CollectionUtils.isEmpty(postingList) && internalUser == null){
            return ResponseEntity.status(530).body(new ResponseWrapper( "Invalid login"));
        }

        /*Date now = new Date();
        StringBuffer sb = new StringBuffer();
        sb.append("Success");
        String logDetails = sb.toString();
        auditLogMapper.insertAuditLog(new AuditLog(now, "", ui,
                Constant.AUDIT_TYPE_DESCRIPTION_ADM, Constant.AUDIT_ACTION_DESCRIPTION_GET_POSTING_LIST, "", logDetails));*/

        auditTrailApi.simpleLog(AuditTrailApi.AuditContext.simpleLogBuilder(
                internalUser != null ? AuditLoginType.NON_PICS : AuditLoginType.PICS,
                String.valueOf(internalUser != null ? internalUser.getId():postingList.get(0).getAkPost()),
                "",
                "Get User Active Posting",
                "Search",
                "Get User Active Posting Successfully"
        ).build(), ui);

        if(!CollectionUtils.isEmpty(postingList)){
            return SystemResponseHelper.ok("Get Active Posting Successfully", new PostingWrapper("PICS", postingList, null));
        }else{
            return SystemResponseHelper.ok("Get Active Posting Successfully", new PostingWrapper("NONPICS", null, internalUser));
        }
    }

    @PostMapping("/api/v1/internal/authorization/dpToken/generate")
    public ResponseEntity<Object> generateDPToken(@RequestBody GenerateDPTokenRequest request){

        logger.info("----- Internal Login - Generate DP Token for ui : %s -----".formatted(request.getUi()));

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
        }

        val token = JwtUtil.generateTokenForDp(request.getUi());

        Date now = new Date();
        StringBuffer sb = new StringBuffer();
        sb.append("Success");
        String logDetails = sb.toString();
//        auditLogMapper.insertAuditLog(new AuditLog(now, "", ui,
//                Constant.AUDIT_TYPE_DESCRIPTION_ADM, Constant.AUDIT_ACTION_DESCRIPTION_GENERATE_DP_TOKEN, "", logDetails));

        auditTrailApi.simpleLog(AuditTrailApi.AuditContext.simpleLogBuilder(
                internalUser != null ? AuditLoginType.NON_PICS : AuditLoginType.PICS,
                String.valueOf(internalUser != null ? internalUser.getId():postingList.get(0).getAkPost()),
                "",
                "Internal Login - Generate DP Token for ui",
                "Generate DP Token",
                "Internal Login - Generate DP Token for ui"
        ).build(), request.getUi());

        return ResponseEntity.ok(token);
    }

    @PostMapping("/api/v1/internal/authorization/dpToken/generate/proxy")
    public ResponseEntity<ResponseWrapper> generateDPTokenForLoginPage(
            @RequestBody GenerateDPTokenRequest request,
            HttpServletResponse response){

        logger.info("----- Internal Login - Generate DP Token for ui : %s -----".formatted(request.getUi()));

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
        }

        val token = JwtUtil.generateTokenForDp(request.getUi());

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

        auditTrailApi.simpleLog(AuditTrailApi.AuditContext.simpleLogBuilder(
                internalUser != null ? AuditLoginType.NON_PICS : AuditLoginType.PICS,
                String.valueOf(internalUser != null ? internalUser.getId():postingList.get(0).getAkPost()),
                "",
                "Internal Login - Generate DP Token for ui",
                "Generate DP Token",
                "Internal Login - Generate DP Token for ui"
        ).build(), request.getUi());
        return SystemResponseHelper.ok("Generate Token Success", null);
    }

    @Autowired
    private RemoteCacheManager remoteCacheManager;

    @GetMapping(path="/test")
    public String test(){
        val cache = remoteCacheManager.getCache("test");

        cache.put("abc", "abc" );
        cache.put("eee", "fff", 5, TimeUnit.MINUTES);
        return "test";
    }

    @PostMapping(path="/api/v1/internal/authorization/user-info")
    public ResponseEntity<ResponseWrapper> getInternalUserInfo(HttpServletRequest request, @CookieValue(name = "access_token") String accessToken){

        logger.info("---------- get User Info ---------");

        if(StringUtils.isBlank(accessToken)){
            return ResponseEntity.status(530).body(new ResponseWrapper("No Data is found"));
        }

        logger.info("after checking empty access token");

        final String requestTokenHeader = request.getHeader("Authorization");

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
            internalNoPicsUser = internalUserService.getInternalNoPicsUserByUi(ui);
            privilegeMap = internalUserService.findNoPicsUserPrivilegesByUi(ui);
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
        userInfo.setAccUi(ui);
        userInfo.setLoginType(loginType);
        //Map<String, PrivilegeItem> privilegesMap = userService.getUserPrivilegesForInternal(Integer.parseInt(akPost));
        //userInfo.privilegesMap = privilegesMap;

        logger.info("after load privilegeMap");

        auditTrailApi.simpleLog(AuditTrailApi.AuditContext.simpleLogBuilder(
                AuditLoginType.fromValue(loginType),
                accId,
                "",
                "Get User Info",
                "Search",
                "Get User Info Succeeded"
        ).build(), accId);

        return SystemResponseHelper.ok("Get User Info Succeeded", userInfo);
    }

    @PostMapping(value = "/api/v1/internal/authorization/non-pics-login")
    public ResponseEntity<Object> loginForNonPics(
            @CookieValue("dp_token") String dpToken,
            @RequestBody NonPicsLoginRequest request,
            HttpServletResponse response) throws Exception {

        Long internalNoPicsUserId = request.getInternalNoPicsUserId();

        logger.info("----Non PICS login begins---- akPost: %s".formatted(String.valueOf(internalNoPicsUserId)));

        var ui = JwtUtil.getUsernameFromDpToken(dpToken);
        if(StringUtils.isBlank(ui)){
            return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized"));
        }

        val internalNoPicsUser = internalUserService.getInternalNoPicsUserByUi(ui);

        if(internalNoPicsUser.getId() != internalNoPicsUserId){
            return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized"));
        }

        val currentTime = internalUserService.getCurrentTime();

        if(!StringUtils.equals(internalNoPicsUser.getOneTimePwd(), request.getOtp()) ||
                currentTime.isAfter(internalNoPicsUser.getOneTimePwdExpireTime())
                ){
            return ResponseEntity.status(401).body(new ResponseWrapper("Invalid One-Time Password"));
        }

        internalUserService.updateCaseReferenceByNonPicsUserId(internalNoPicsUserId, request.getCaseRef(),"N");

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

        return ResponseEntity.ok("Login success");
    }


    @PostMapping(value = "/api/v1/internal/authorization/dp-login")
    public ResponseEntity<Object> loginForDP(
            @CookieValue("dp_token") String dpToken,
            @RequestBody DpLoginRequest request,
            HttpServletResponse response) throws Exception {

        String akPost = request.getAkPost();

        logger.info("----DP login begins---- akPost: %s".formatted(akPost));

        var ui = JwtUtil.getUsernameFromDpToken(dpToken);
        if(StringUtils.isBlank(ui)){
            return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized"));
        }

        val postingList = picsPostHistoryService.findActivePostingByUiAkPost(akPost, ui);

        if(CollectionUtils.isEmpty(postingList)){
            return ResponseEntity.status(530).body(new ResponseWrapper("Invalid Login"));
        }

        if(StringUtils.isBlank(request.getCaseRef())){
            return ResponseEntity.status(530).body(new ResponseWrapper("Please input Case Reference"));
        }

        internalPicsUserService.updateCaseRefByAkPost(akPost, request.getCaseRef(),"P");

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

        return ResponseEntity.ok("Login success");
    }
}
