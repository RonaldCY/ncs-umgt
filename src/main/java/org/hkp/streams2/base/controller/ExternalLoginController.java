package org.hkp.streams2.base.controller;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.SignatureException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.val;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dto.login.ExternalAuthRequest;
import org.hkp.streams2.base.dto.login.GenerateOTPTokenRequest;
import org.hkp.streams2.base.dto.user.ExternalLoginRequest;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.model.User;
import org.hkp.streams2.base.response.ResponseWrapper;
import org.hkp.streams2.base.response.SystemResponseHelper;
import org.hkp.streams2.base.service.LoginCaptchaService;
import org.hkp.streams2.base.service.SysMailService;
import org.hkp.streams2.base.service.UserService;
import org.hkp.streams2.base.service.UserSessionService;
import org.hkp.streams2.base.util.JwtUtil;
import org.hkp.streams2.base.util.UserPasswordEncoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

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
        if(!localLoginEnabled){
            String captchaWord;
            try {
                captchaWord = userSessionService.getCaptchaWord(sessionId);
            }catch (Exception e){
                response.addHeader("X-Error-Code", "E-001");
                return ResponseEntity.status(401).body(new ResponseWrapper("Invalid Session"));
            }

            if(!StringUtils.equals(captchaWord, request.getCaptcha())){
                response.addHeader("X-Error-Code", "E-002");
                return ResponseEntity.status(401).body(new ResponseWrapper("Invalid Captcha"));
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

        val otpToken = JwtUtil.generateTokenForOTP(String.valueOf(user.getId()));

        val cookie =
                ResponseCookie.from("e_otp_token", otpToken).maxAge(60 * 60)
                        .path("/")
                        .httpOnly(true)
                        .sameSite("lax")
                        .secure(cookieSecure)
                        .build();
        response.setHeader(HttpHeaders.SET_COOKIE, cookie.toString());

        Date now = new Date();
        StringBuffer sb = new StringBuffer();
        sb.append("Success");
        String logDetails = sb.toString();
//        auditLogMapper.insertAuditLog(new AuditLog(now, "", ui,
//                Constant.AUDIT_TYPE_DESCRIPTION_ADM, Constant.AUDIT_ACTION_DESCRIPTION_GENERATE_DP_TOKEN, "", logDetails));

        return SystemResponseHelper.ok("Generate Token Success", user.getId());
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
            return ResponseEntity.status(401).body(new ResponseWrapper("Invalid One-Time Password"));
        }

        val token = JwtUtil.generateTokenForInternal(String.valueOf(userId), user.getStaffName(), "E");

        val cookie =
                ResponseCookie.from("access_token", token).maxAge(12 * 3600)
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

}
