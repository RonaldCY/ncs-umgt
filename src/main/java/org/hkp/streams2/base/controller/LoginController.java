package org.hkp.streams2.base.controller;

import jakarta.servlet.http.HttpServletResponse;
import lombok.val;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dto.login.DpLoginRequest;
import org.hkp.streams2.base.dto.login.GenerateDPTokenRequest;
import org.hkp.streams2.base.response.ResponseWrapper;
import org.hkp.streams2.base.response.SystemResponseHelper;
import org.hkp.streams2.base.service.PicsFdaPostHistoryService;
import org.hkp.streams2.base.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

@RestController
public class LoginController {

    private final Logger logger = LogManager.getLogger(LoginController.class);

    @Autowired
    private PicsFdaPostHistoryService picsPostHistoryService;

    @Value("#{new Boolean('${cookie.secure}')}")
    private Boolean cookieSecure;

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

        if(CollectionUtils.isEmpty(postingList)){
            return ResponseEntity.status(530).body(new ResponseWrapper( "Invalid login"));
        }

        /*Date now = new Date();
        StringBuffer sb = new StringBuffer();
        sb.append("Success");
        String logDetails = sb.toString();
        auditLogMapper.insertAuditLog(new AuditLog(now, "", ui,
                Constant.AUDIT_TYPE_DESCRIPTION_ADM, Constant.AUDIT_ACTION_DESCRIPTION_GET_POSTING_LIST, "", logDetails));*/

        return SystemResponseHelper.ok("Get Active Posting Successfully", postingList);
    }

    @PostMapping("/api/v1/internal/authorization/dpToken/generate")
    public ResponseEntity<Object> generateDPToken(@RequestBody GenerateDPTokenRequest request){

        logger.info("----- Internal Login - Generate DP Token for ui : %s -----".formatted(request.getUi()));

        if(StringUtils.isBlank(request.getUi())){
            return ResponseEntity.status(401).body(new ResponseWrapper("Unauthorized"));
        }

        val postingList = picsPostHistoryService.findActivePostingByUi(request.getUi());

        if(CollectionUtils.isEmpty(postingList)){
            return ResponseEntity.status(530).body(new ResponseWrapper("Invalid Login"));
        }

        val token = JwtUtil.generateTokenForDp(request.getUi());

        Date now = new Date();
        StringBuffer sb = new StringBuffer();
        sb.append("Success");
        String logDetails = sb.toString();
//        auditLogMapper.insertAuditLog(new AuditLog(now, "", ui,
//                Constant.AUDIT_TYPE_DESCRIPTION_ADM, Constant.AUDIT_ACTION_DESCRIPTION_GENERATE_DP_TOKEN, "", logDetails));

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

        if(CollectionUtils.isEmpty(postingList)){
            return ResponseEntity.status(530).body(new ResponseWrapper("Invalid Login"));
        }

        val token = JwtUtil.generateTokenForDp(request.getUi());

        val cookie =
                ResponseCookie.from("dp_token", token).maxAge(5 * 3600)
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

        val token = JwtUtil.generateTokenForInternal(akPost, ui);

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
