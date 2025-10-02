package org.hkp.streams2.base.controller;

import jakarta.servlet.http.HttpServletResponse;
import lombok.val;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dto.login.GenerateOTPTokenRequest;
import org.hkp.streams2.base.dto.user.ExternalLoginRequest;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.response.ResponseWrapper;
import org.hkp.streams2.base.response.SystemResponseHelper;
import org.hkp.streams2.base.service.UserService;
import org.hkp.streams2.base.service.UserSessionService;
import org.hkp.streams2.base.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

@RestController
@RequestMapping("external-user-svc")
public class ExternalLoginController {
    private final Logger logger = LogManager.getLogger(ExternalLoginController.class);

    @Value("#{new Boolean('${cookie.secure}')}")
    private Boolean cookieSecure;

    @Autowired
    private UserSessionService userSessionService;

    @Autowired
    private UserService userService;

    @PostMapping("/api/v1/external/authorization/otpToken/generate")
    public ResponseEntity<ResponseWrapper> generateDPTokenForLoginPage(
            @RequestBody GenerateOTPTokenRequest request,
            @CookieValue(name = "s_session_id") String sessionId,
            HttpServletResponse response) throws SystemException {

        logger.info("----- External Login - Generate OTP Token for email : %s, captcha: %s -----".formatted(request.getEmail(), request.getCaptcha()));

        if(StringUtils.isBlank(sessionId) || StringUtils.isBlank(request.getEmail()) || StringUtils.isBlank(request.getPassword())){
            return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized"));
        }

        val captchaWord = userSessionService.getCaptchaWord(sessionId);

        if(!StringUtils.equals(captchaWord, request.getCaptcha())){
            return ResponseEntity.status(530).body(new ResponseWrapper("Invalid Captcha"));
        }

        val user = userService.findActiveUserByEmail(request.getEmail());

        if(user == null){
            return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized"));
        }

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

        return SystemResponseHelper.ok("Generate Token Success", null);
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
            return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized"));
        }

        val user = userService.findActiveUserById(userId);

        if(user.getId() != Long.parseLong(tokenUserId)){
            return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized"));
        }

        val currentTime = userService.getCurrentTime();

        if(!StringUtils.equals(user.getOneTimePwd(), request.getOtp()) ||
                currentTime.isAfter(user.getOneTimePwdExpireTime())
        ){
            return ResponseEntity.status(401).body(new ResponseWrapper("Invalid One-Time Password"));
        }

        val token = JwtUtil.generateTokenForInternal(String.valueOf(userId), user.getStaffName(), "N");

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
