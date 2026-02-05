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
import org.hkp.streams2.base.dto.internal_pics_user.PrivilegeItem;
import org.hkp.streams2.base.dto.login.ExternalAuthRequest;
import org.hkp.streams2.base.dto.login.GenerateOTPTokenRequest;
import org.hkp.streams2.base.dto.user.ExternalLoginRequest;
import org.hkp.streams2.base.dto.user.search.ExternalUserInfo;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.model.InternalNoPicsUser;
import org.hkp.streams2.base.model.Streams2Org;
import org.hkp.streams2.base.model.User;
import org.hkp.streams2.base.response.ResponseWrapper;
import org.hkp.streams2.base.response.SystemResponseHelper;
import org.hkp.streams2.base.service.*;
import org.hkp.streams2.base.util.JwtUtil;
import org.hkp.streams2.base.util.UserPasswordEncoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.Map;

@RestController
@RequestMapping("external-usr-mgmt-svc")
public class ExternalLoginController {
    private final Logger logger = LogManager.getLogger(ExternalLoginController.class);

    @Value("#{new Boolean('${cookie.secure}')}")
    private Boolean cookieSecure;

    @Value("#{new Boolean('${local.login.enable}')}")
    private Boolean localLoginEnabled;

    @Autowired
    private UserSessionService userSessionService;

    @Autowired
    private UserService userService;

    @Autowired
    private UserPasswordEncoder userPasswordEncoder;

    @Autowired
    private SysMailService sysMailService;

    @Autowired
    private LoginCaptchaService loginCaptchaService;

    @Autowired
    private Streams2OrgService streams2OrgService;

    @Autowired
    private AuditTrailApi auditTrailApi;

    @RequestMapping(value = "/api/v1/authorization/ext/otp/generate", method = RequestMethod.POST)
    public ResponseEntity<ResponseWrapper> generateOTPTokenForExternal(
            @RequestBody ExternalAuthRequest externalAuthRequest,
            @CookieValue(name = "e_otp_token") String otpToken,
          HttpServletResponse response) throws Exception {

        logger.info("auth/login begins");


        if(StringUtils.isBlank(otpToken)){
            return ResponseEntity.status(530).body(new ResponseWrapper("No Data is found"));
        }

        logger.info("after checking empty access token");
        logger.info("otpToken token : xxxxxxxxxxxxxxxxxxxx : %s".formatted(otpToken));

        // JWT Token is in the form "Bearer token". Remove Bearer word and get
        // only the Token

        String accId = null;

        try {
            accId = JwtUtil.getUsernameFromOTPToken(otpToken);
            logger.info("accId: " + accId);
        } catch (IllegalArgumentException e) {
            System.out.println("Unable to get JWT Token");
        } catch (ExpiredJwtException e) {
            System.out.println("JWT Token has expired");
        } catch (SignatureException e){
            System.out.println("Invalid Token");
        }

        logger.info("ext request accId: " + externalAuthRequest.getUserId());
        if(!StringUtils.equals(accId, externalAuthRequest.getUserId())){
            return ResponseEntity.status(530).body(new ResponseWrapper("No Data is found"));
        }

        User user = userService.findActiveUserById(externalAuthRequest.getUserId());
        if (user == null) {
            String loginFailedMsg = "User (" + externalAuthRequest.getUserId() + ") is not found.";
//            auditLogMapper.insertAuditLog(new AuditLog(new Date(), null, null,
//                    Constant.AUDIT_TYPE_DESCRIPTION_ADM, Constant.AUDIT_ACTION_DESCRIPTION_LOGIN_FAILED, "", loginFailedMsg));
            return ResponseEntity.status(530).body(new ResponseWrapper("Invalid Login", null));
        }

        String loginFailedMsg = user.getStaffName() + " login failed.";
        if (user.isLocked()) {
//            auditLogMapper.insertAuditLog(new AuditLog(new Date(), String.valueOf(user.getId()), user.getStaffName(),
//                    Constant.AUDIT_TYPE_DESCRIPTION_ADM, Constant.AUDIT_ACTION_DESCRIPTION_LOGIN_FAILED_LOCKED, "", loginFailedMsg));
            return ResponseEntity.status(530).body(new ResponseWrapper("Account is locked", null));
        }

        auditTrailApi.simpleLog(AuditTrailApi.AuditContext.simpleLogBuilder(
                AuditLoginType.EXTERNAL,
                accId,
                "",
                "External User One-Time Password Generation",
                "Generation One-Time Password",
                "External User One-Time Password Generation"
        ).build(), accId);

        sysMailService.sendOtpForExternal(user.getId(), user.getEmail());
//        return userService.sendOneTimePassword(user);

//        if (!userPasswordEncoder.matches(authenticationRequest.getPassword(), user.getPassword())) {
//            // add times of Failed Login Attempts
//            if (user.getFailedLoginAttempts() >= 4){
//                userService.updateFailedLoginAttempts(user.getUserName(), true);
//            }else{
//                userService.updateFailedLoginAttempts(user.getUserName(), false);
//            }
//            auditLogMapper.insertAuditLog(new AuditLog(new Date(), String.valueOf(user.getId()), user.getStaffName(),
//                    Constant.AUDIT_TYPE_DESCRIPTION_ADM, Constant.AUDIT_ACTION_DESCRIPTION_LOGIN_FAILED, "", loginFailedMsg));
//            return ResponseEntity.status(530).body(new ResponseWrapper(false, 530, "Invalid Login"));
//        }
//        logger.info("after authen");
//
//        logger.info("after load User Detail");
//        final String token = JwtUtil.generateTokenForOTP(String.valueOf(user.getId()));
//        logger.info("after gen token");
//
//        val cookie =
//                ResponseCookie.from("otp_token", token).maxAge( 3600)
//                        .path("/")
//                        .httpOnly(true)
//                        .sameSite("lax")
//                        .secure(cookieSecure)
//                        .build();
//
//        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
//
//        //response.setHeader("Authorization", "Bearer " + token);
//
//        // set last login time
//        //userService.updateLastLoginTime(user.getId());
//
//        // add audit log
//        Date now = new Date();
//        StringBuffer sb = new StringBuffer();
//        sb.append("Username and password successfully verify");
//        String logDetails = sb.toString();

        return SystemResponseHelper.ok("Send OTP Success", null);
    }

    @RequestMapping(value = "/api/v1/authorization/ext/otp/resend", method = RequestMethod.POST)
    public ResponseEntity<ResponseWrapper> resendOTPTokenForExternal(
            @RequestBody ExternalAuthRequest externalAuthRequest,
            @CookieValue(name = "e_otp_token") String otpToken,
            HttpServletResponse response) throws Exception {

        logger.info("auth/login begins");


        if(StringUtils.isBlank(otpToken)){
            return ResponseEntity.status(530).body(new ResponseWrapper("No Data is found"));
        }

        logger.info("after checking empty access token");
        logger.info("otpToken token : xxxxxxxxxxxxxxxxxxxx : %s".formatted(otpToken));

        // JWT Token is in the form "Bearer token". Remove Bearer word and get
        // only the Token

        String accId = null;

        try {
            accId = JwtUtil.getUsernameFromOTPToken(otpToken);
            logger.info("accId: " + accId);
        } catch (IllegalArgumentException e) {
            System.out.println("Unable to get JWT Token");
        } catch (ExpiredJwtException e) {
            System.out.println("JWT Token has expired");
        } catch (SignatureException e){
            System.out.println("Invalid Token");
        }

        logger.info("ext request accId: " + externalAuthRequest.getUserId());
        if(!StringUtils.equals(accId, externalAuthRequest.getUserId())){
            return ResponseEntity.status(530).body(new ResponseWrapper("No Data is found"));
        }

        User user = userService.findActiveUserById(externalAuthRequest.getUserId());
        if (user == null) {
            String loginFailedMsg = "User (" + externalAuthRequest.getUserId() + ") is not found.";
//            auditLogMapper.insertAuditLog(new AuditLog(new Date(), null, null,
//                    Constant.AUDIT_TYPE_DESCRIPTION_ADM, Constant.AUDIT_ACTION_DESCRIPTION_LOGIN_FAILED, "", loginFailedMsg));
            return ResponseEntity.status(530).body(new ResponseWrapper("Invalid Login", null));
        }

        String loginFailedMsg = user.getStaffName() + " login failed.";
        if (user.isLocked()) {
//            auditLogMapper.insertAuditLog(new AuditLog(new Date(), String.valueOf(user.getId()), user.getStaffName(),
//                    Constant.AUDIT_TYPE_DESCRIPTION_ADM, Constant.AUDIT_ACTION_DESCRIPTION_LOGIN_FAILED_LOCKED, "", loginFailedMsg));
            return ResponseEntity.status(530).body(new ResponseWrapper("Account is locked", null));
        }

        auditTrailApi.simpleLog(AuditTrailApi.AuditContext.simpleLogBuilder(
                AuditLoginType.EXTERNAL,
                accId,
                "",
                "External User One-Time Password Resend",
                "Resend One-Time Password",
                "External User One-Time Password Resend"
        ).build(), accId);

        sysMailService.sendOtpForExternal(user.getId(), user.getEmail());
//        return userService.sendOneTimePassword(user);

//        if (!userPasswordEncoder.matches(authenticationRequest.getPassword(), user.getPassword())) {
//            // add times of Failed Login Attempts
//            if (user.getFailedLoginAttempts() >= 4){
//                userService.updateFailedLoginAttempts(user.getUserName(), true);
//            }else{
//                userService.updateFailedLoginAttempts(user.getUserName(), false);
//            }
//            auditLogMapper.insertAuditLog(new AuditLog(new Date(), String.valueOf(user.getId()), user.getStaffName(),
//                    Constant.AUDIT_TYPE_DESCRIPTION_ADM, Constant.AUDIT_ACTION_DESCRIPTION_LOGIN_FAILED, "", loginFailedMsg));
//            return ResponseEntity.status(530).body(new ResponseWrapper(false, 530, "Invalid Login"));
//        }
//        logger.info("after authen");
//
//        logger.info("after load User Detail");
//        final String token = JwtUtil.generateTokenForOTP(String.valueOf(user.getId()));
//        logger.info("after gen token");
//
//        val cookie =
//                ResponseCookie.from("otp_token", token).maxAge( 3600)
//                        .path("/")
//                        .httpOnly(true)
//                        .sameSite("lax")
//                        .secure(cookieSecure)
//                        .build();
//
//        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
//
//        //response.setHeader("Authorization", "Bearer " + token);
//
//        // set last login time
//        //userService.updateLastLoginTime(user.getId());
//
//        // add audit log
//        Date now = new Date();
//        StringBuffer sb = new StringBuffer();
//        sb.append("Username and password successfully verify");
//        String logDetails = sb.toString();

        return SystemResponseHelper.ok("Send OTP Success", null);
    }


    @PostMapping("/api/v1/external/authorization/otpToken/generate")
    public ResponseEntity<ResponseWrapper> generateDPTokenForLoginPage(
            @RequestBody GenerateOTPTokenRequest request,
            @CookieValue(name = "e_session_id", required = false) String sessionId,
            HttpServletResponse response) throws SystemException {

        logger.info("----- External Login - Generate OTP Token for email : %s, captcha: %s -----".formatted(request.getEmail(), request.getCaptcha()));

//        if((StringUtils.isBlank(sessionId)) || StringUtils.isBlank(request.getEmail()) || StringUtils.isBlank(request.getPassword())){
//            return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized"));
//        }
        logger.info(localLoginEnabled);
        if(!localLoginEnabled){
            String captchaWord;
            try {
                captchaWord = userSessionService.getCaptchaWord(sessionId);
            }catch (Exception e){
                response.addHeader("X-Error-Code", "E-001");
                return ResponseEntity.status(401).body(new ResponseWrapper("Renew CAPTCHA"));
            }

            if(!StringUtils.equals(captchaWord, request.getCaptcha())){
                response.addHeader("X-Error-Code", "E-002");
                return ResponseEntity.status(401).body(new ResponseWrapper("Invalid CAPTCHA"));
            }
        }

        val user = userService.findByEmail(request.getEmail());

        if(user == null){
            response.addHeader("X-Error-Code", "E-003");
            return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized"));
        }

        if(user.isLocked()){
            response.addHeader("X-Error-Code", "E-004");
            return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized"));
        }

        if(user.isDisabled()){
            response.addHeader("X-Error-Code", "E-005");
            return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized"));
        }

        if (!userPasswordEncoder.matches(request.getPassword(), user.getPassword())) {
            // add times of Failed Login Attempts
            if (user.getFailedLoginAttempts() >= 4){
                userService.updateFailedLoginAttempts(user.getId(), true);
            }else{
                userService.updateFailedLoginAttempts(user.getId(), false);
            }
//            auditLogMapper.insertAuditLog(new AuditLog(new Date(), String.valueOf(user.getId()), user.getStaffName(),
//                    Constant.AUDIT_TYPE_DESCRIPTION_ADM, Constant.AUDIT_ACTION_DESCRIPTION_LOGIN_FAILED, "", loginFailedMsg));
            response.addHeader("X-Error-Code", "E-006");
            return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized"));
        }
        logger.info("after authen");
        if(!localLoginEnabled){

            val newCaptchaPair = userService.generateSessionId();

            logger.info("e_session_id value: {}", newCaptchaPair.getLeft());

            val cookieSession =
                    ResponseCookie.from("e_session_id", newCaptchaPair.getLeft())
                            .path("/")
                            .httpOnly(true)

                            .sameSite("lax")
                            .secure(cookieSecure)
                            .build();

            response.addHeader(HttpHeaders.SET_COOKIE, cookieSession.toString());

        }

        val otpToken = JwtUtil.generateTokenForOTP(String.valueOf(user.getId()));

        val cookieOtp =
                ResponseCookie.from("e_otp_token", otpToken)
                        .path("/")
                        .httpOnly(true)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();
        response.addHeader(HttpHeaders.SET_COOKIE, cookieOtp.toString());

        logger.info("e_otp_token cookie string: {}", cookieOtp.toString());
        Date now = new Date();
        StringBuffer sb = new StringBuffer();
        sb.append("Success");
        String logDetails = sb.toString();
//        auditLogMapper.insertAuditLog(new AuditLog(now, "", ui,
//                Constant.AUDIT_TYPE_DESCRIPTION_ADM, Constant.AUDIT_ACTION_DESCRIPTION_GENERATE_DP_TOKEN, "", logDetails));

        auditTrailApi.simpleLog(AuditTrailApi.AuditContext.simpleLogBuilder(
                AuditLoginType.EXTERNAL,
                user.getId().toString(),
                "",
                "External Login - Generate OTP Token",
                "Generate OTP Token",
                "External Login - Generate OTP Token for email"
        ).build(), request.getEmail());

        return SystemResponseHelper.ok("Generate Token Success", user.getId());
    }

    @GetMapping("/api/v1/external/authorization/erase_token")
    public ResponseEntity<Object> eraseToken(HttpServletResponse response) throws SystemException {
        val deleteCookie =
                ResponseCookie.from("access_token", null)
                        .path("/")
                        .maxAge(0)
                        .httpOnly(true)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();

        response.addHeader(HttpHeaders.SET_COOKIE, deleteCookie.toString());
        return ResponseEntity.ok("Please try to login again");
    }

    @PostMapping("/api/v1/external/authorization/logout")
    public ResponseEntity<Object> logout(
            @CookieValue(name = "access_token") String accessToken,
            HttpServletResponse response) throws SystemException {

        var tokenUserId = JwtUtil.getUsernameFromToken(accessToken);
        if(StringUtils.isBlank(tokenUserId)){
            response.addHeader("X-Error-Code", "E-OTP-001");
            return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized"));
        }

        logger.info("----External User logout begins---- Id: %s".formatted(String.valueOf(tokenUserId)));

        val deleteCookie =
                ResponseCookie.from("access_token", null)
                        .path("/")
                        .maxAge(0)
                        .httpOnly(true)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();

        response.addHeader(HttpHeaders.SET_COOKIE, deleteCookie.toString());

        Date now = new Date();
        StringBuffer sb = new StringBuffer();
        sb.append("Success");
        String logDetails = sb.toString();
//        auditLogMapper.insertAuditLog(new AuditLog(now, request.getAkPost(), ui,
//                Constant.AUDIT_TYPE_DESCRIPTION_ADM, Constant.AUDIT_ACTION_DESCRIPTION_LOGIN, "", logDetails));

        auditTrailApi.simpleLog(
                AuditTrailApi.AuditContext.simpleLogBuilder(
                        AuditLoginType.fromValue("E"),
                        tokenUserId,
                        "",
                        "Login Out",
                        "Login Out",
                        "User Login Out"
                ).build(), tokenUserId
        );

        return ResponseEntity.ok(new ResponseWrapper("Login success", null));
    }

    @PostMapping("/api/v1/external/authorization/login")
    public ResponseEntity<Object> loginForExternal(
            @RequestBody ExternalLoginRequest request,
            @CookieValue(name = "e_otp_token") String otpToken,
            HttpServletResponse response) throws SystemException {

        String userId = request.getUserId();

        logger.info("----External User login begins---- Id: %s".formatted(String.valueOf(userId)));

        var tokenUserId = JwtUtil.getUsernameFromOTPToken(otpToken);
        if(StringUtils.isBlank(tokenUserId)){
            response.addHeader("X-Error-Code", "E-OTP-001");
            return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized"));
        }

        val user = userService.findActiveUserById(userId);

        if(user.getId() != Long.parseLong(tokenUserId)){
            response.addHeader("X-Error-Code", "E-OTP-002");
            return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized"));
        }

        val currentTime = userService.getCurrentTime();

        if(!StringUtils.equals(user.getOneTimePwd(), request.getOtp()) ||
                currentTime.isAfter(user.getOneTimePwdExpireTime())
        ){
            response.addHeader("X-Error-Code", "E-OTP-003");
            return ResponseEntity.status(401).body(new ResponseWrapper("Invalid User"));
        }

        val token = JwtUtil.generateTokenForInternal(String.valueOf(userId), user.getStaffName(), "E");

        val cookie =
                ResponseCookie.from("access_token", token)
                        .path("/")
                        .httpOnly(true)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();

        val deleteCookie =
                ResponseCookie.from("e_otp_token", null)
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
        userService.resetFailedLoginAttemptsTimes(userId);

        auditTrailApi.simpleLog(AuditTrailApi.AuditContext.simpleLogBuilder(
                AuditLoginType.EXTERNAL,
                userId,
                "",
                "External User Login",
                "Login",
                "External User Login"
        ).build(), userId);



        return ResponseEntity.ok(new ResponseWrapper("Login success", null));
    }

//    @GetMapping(path = "/api/v1/authorization/captcha-image")
//    public ResponseEntity<ResponseWrapper> getCaptchaImage(
//            HttpServletRequest httpServletRequest,
//            @CookieValue(value = "e_session_id", required = false) String sessionId) throws SystemException{
//        if(localLoginEnabled){
//            return loginCaptchaService.getCaptchaImage(httpServletRequest, "abcd");
//        }
//        val captchaWord = userSessionService.getCaptchaWord(sessionId);
//        return loginCaptchaService.getCaptchaImage(httpServletRequest, captchaWord);
//    }

    @PostMapping(path = "/api/v1/external/authorization/user-info")
    public ResponseEntity<ResponseWrapper> getInternalUserInfo(HttpServletRequest request, @CookieValue(name = "access_token") String accessToken) {

        logger.info("---------- get User Info ---------");

        if (StringUtils.isBlank(accessToken)) {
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
            if(StringUtils.isBlank(accId)){
                return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized"));
            }

            val user = userService.findActiveUserById(accId);
            if (user == null) {
                return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized"));
            }

            if(user.getId() != Long.parseLong(accId)){
                return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized"));
            }

            logger.info("user login ,id:{},email:{},",user.getId(),user.getEmail());

//            accId = JwtUtil.getUsernameFromToken(accessToken);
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

        Map<String, PrivilegeItem> privilegeMap;
        User user = userService.findActiveUserById(accId);
        privilegeMap = userService.findUserPrivilegesByAccId(user.getId());
        String institutionId = user.getInstitutionId();
        Streams2Org streams2Org = streams2OrgService.loadStreamsOrgDetail(Long.valueOf(institutionId),accId,loginType,"");

        val userInfo = new ExternalUserInfo();
        if (null != streams2Org){
            userInfo.setOrganName(streams2Org.getName());
            userInfo.setDdlIndustryCategory(streams2Org.getIndustryCategory());
        }
        userInfo.setPrivilegeMap(privilegeMap);
        userInfo.setAccId(Long.valueOf(accId));
        userInfo.setAccUi(user.getStaffName());
        userInfo.setAccName(user.getStaffName());
        userInfo.setLoginType(loginType);

        userInfo.setInstId(institutionId);
        userInfo.setFax(user.getFax());
        userInfo.setPhoneNumber(user.getPhoneNumber());
        userInfo.setEmail(user.getEmail());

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
}
