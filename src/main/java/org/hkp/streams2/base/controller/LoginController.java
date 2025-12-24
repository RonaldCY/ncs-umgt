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
import org.hkp.streams2.base.util.HostHolder;
import org.hkp.streams2.base.util.JwtUtil;
import org.hkp.streams2.base.util.ResponseEntityUtils;
import org.infinispan.client.hotrod.RemoteCacheManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import java.util.*;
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
    @Autowired
    private HostHolder hostHolder;

    @PostMapping(value = "/api/v1/internal/authorization/logout")
    public ResponseEntity<Object> logout(HttpServletRequest httpServletRequest, @RequestBody JSONObject body,
            @CookieValue(name = "access_token", required = false) String accessToken,
            HttpServletResponse response) {

        logger.info("========== Logout Process Started ==========");

        // Forward request through FeignClient
        String reportApiPath = httpServletRequest.getRequestURI();
        HttpHeaders requestHeaders = resetRequestHeader(httpServletRequest);
        ResponseEntity<Object> feignResponse = dpServiceClient.getRequestForIntelSharingReportWithPost(body, requestHeaders, reportApiPath);

        return ResponseEntityUtils.buildResponse(feignResponse);
    }
    @PostMapping("/api/v1/internal/authorization/dpToken/generate/proxy")
    public ResponseEntity<Object> generateDPTokenForLoginPage(HttpServletRequest httpServletRequest,
            @RequestBody GenerateDPTokenRequest request,
            HttpServletResponse response){

        logger.info("----- Internal Login - Generate DP Token for ui : %s -----".formatted(request.getUi()));

        // Forward request through FeignClient
        String reportApiPath = httpServletRequest.getRequestURI();
        HttpHeaders requestHeaders = resetRequestHeader(httpServletRequest);
        ResponseEntity<Object> feignResponse = dpServiceClient.getRequestForIntelSharingReportWithPost(request, requestHeaders, reportApiPath);

        return ResponseEntityUtils.buildResponse(feignResponse);
    }
    @GetMapping(value = "/api/v1/internal/authorization/postings")
    public ResponseEntity<Object> getPostingsByDpToken(HttpServletRequest httpServletRequest,
            @CookieValue(name = "dp_token", required = false) String dpToken,
            HttpServletResponse response) {

        logger.info("========== Get Postings By DP Token Started ==========");

        // Forward request through FeignClient
        String reportApiPath = httpServletRequest.getRequestURI();
        HttpHeaders requestHeaders = resetRequestHeader(httpServletRequest);
        ResponseEntity<Object> feignResponse = dpServiceClient.getRequestForIntelSharingReportWithGet(requestHeaders, reportApiPath);

        return ResponseEntityUtils.buildResponse(feignResponse);
    }
    @PostMapping("/api/v1/internal/authorization/non-pics/dpToken/generate")
    public ResponseEntity<Object> generateDPTokenForNonPics(HttpServletRequest httpServletRequest,
                                                             @RequestBody GenerateDPTokenRequest request,
                                                             HttpServletResponse response){

        logger.info("========== Generate DP Token for Non-PICS Started ==========");

        // Forward request through FeignClient
        String reportApiPath = httpServletRequest.getRequestURI();
        HttpHeaders requestHeaders = resetRequestHeader(httpServletRequest);
        ResponseEntity<Object> feignResponse = dpServiceClient.getRequestForIntelSharingReportWithPost(request, requestHeaders, reportApiPath);

        return ResponseEntityUtils.buildResponse(feignResponse);
    }
    @PostMapping("/api/v1/internal/authorization/pics/dpToken/generate")
    public ResponseEntity<Object> generateDPTokenForPics(HttpServletRequest httpServletRequest,
                                                         @RequestBody GenerateDPTokenRequest request,
                                                         HttpServletResponse response){

        logger.info("========== Generate DP Token for PICS Started ==========");

        // Forward request through FeignClient
        String reportApiPath = httpServletRequest.getRequestURI();
        HttpHeaders requestHeaders = resetRequestHeader(httpServletRequest);
        ResponseEntity<Object> feignResponse = dpServiceClient.getRequestForIntelSharingReportWithPost(request, requestHeaders, reportApiPath);

        return ResponseEntityUtils.buildResponse(feignResponse);
    }
    @PostMapping(path="/api/v1/internal/authorization/user-info")
    public ResponseEntity<Object> getInternalUserInfo(HttpServletRequest httpServletRequest,
                                                               @CookieValue(name = "access_token", required = false) String accessToken,
                                                                @RequestBody(required = false) GenerateDPTokenRequest body,
                                                               HttpServletResponse response) {

        logger.info("========== Get Internal User Info Started ========== {}", body);

        // Forward request through FeignClient
        String reportApiPath = httpServletRequest.getRequestURI();
        HttpHeaders requestHeaders = resetRequestHeader(httpServletRequest);
        ResponseEntity<Object> feignResponse = dpServiceClient.getRequestForIntelSharingReportWithPost(body, requestHeaders, reportApiPath);

        return ResponseEntityUtils.buildResponse(feignResponse);
    }

    @PostMapping(value = "/api/v1/internal/authorization/dp-login")
    public ResponseEntity<Object> loginForDP(HttpServletRequest httpServletRequest,
            @CookieValue(name = "dp_token", required = false) String dpToken,
            @RequestBody DpLoginRequest request,
            HttpServletResponse response) {

        logger.info("========== DP Login Process Started ==========");

        // Forward request through FeignClient
        String reportApiPath = httpServletRequest.getRequestURI();
        HttpHeaders requestHeaders = resetRequestHeader(httpServletRequest);
        ResponseEntity<Object> feignResponse = dpServiceClient.getRequestForIntelSharingReportWithPost(request, requestHeaders, reportApiPath);

        return ResponseEntityUtils.buildResponse(feignResponse);
    }
    @PostMapping(value = "/api/v1/internal/authorization/non-pics-login")
    public ResponseEntity<Object> NonPicsLoginForDP(HttpServletRequest httpServletRequest,
            @CookieValue(name = "dp_token", required = false) String dpToken,
            @RequestBody NonPicsLoginRequest request,
            HttpServletResponse response) {

        logger.info("========== DP Login Process Started ==========");

        // Forward request through FeignClient
        String reportApiPath = httpServletRequest.getRequestURI();
        HttpHeaders requestHeaders = resetRequestHeader(httpServletRequest);
        ResponseEntity<Object> feignResponse = dpServiceClient.getRequestForIntelSharingReportWithPost(request, requestHeaders, reportApiPath);

        return ResponseEntityUtils.buildResponse(feignResponse);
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
            requestHeaders.add("accName", "xxxxx");
            requestHeaders.add("loginType", accountProfile.getLoginType());
        }
        return requestHeaders;
    }
}
