package org.hkp.streams2.base.security;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.SignatureException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.val;
import org.apache.commons.lang3.StringUtils;
import org.hkp.streams2.base.util.JwtUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Collectors;

@Component
public class JwtFilter extends OncePerRequestFilter {

    private final Logger logger = LoggerFactory.getLogger(JwtFilter.class);

    @Autowired
    private UserDaoDetailsService jwtUserDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {

        String reportApiPath = request.getRequestURI();
        if (request.getCookies() == null) {
            chain.doFilter(request, response);
            return;
        }

        val accessTokenList = Arrays.stream(request.getCookies()).filter((Cookie cookie) -> {
            return StringUtils.equals("access_token", cookie.getName());
        }).collect(Collectors.toList());

        if (CollectionUtils.isEmpty(accessTokenList)) {
            chain.doFilter(request, response);
            return;
        }

//        val isInternal = StringUtils.contains(request.getServletPath(), "/internal/");

        logger.info("doFilterInternal");

        String username = null;
        String jwtToken = CollectionUtils.firstElement(accessTokenList).getValue();
        // JWT Token is in the form "Bearer token". Remove Bearer word and get
        // only the Token
        if(reportApiPath.equals("/error") ||
                reportApiPath.equals("/internal-usr-mgmt-svc/api/v1/internal/authorization/login") ||
                reportApiPath.equals("/internal-usr-mgmt-svc/api/v1/internal/authorization/logout") ||
                reportApiPath.equals("/external-usr-mgmt-svc/api/v1/external/authorization/erase_token") ||
                reportApiPath.equals("/internal-usr-mgmt-svc/api/v1/authorization/srag-login-proxy") ||
                reportApiPath.equals("/internal-usr-mgmt-svc/api/v1/internal/authorization/dpToken/generate") ||
                reportApiPath.equals("/internal-usr-mgmt-svc/api/v1/internal/authorization/dpToken/generate/proxy") ||
                reportApiPath.equals("/internal-usr-mgmt-svc/api/v1/internal/authorization/non-pics/dpToken/generate") ||
                reportApiPath.equals("/internal-usr-mgmt-svc/api/v1/internal/authorization/pics/dpToken/generate") ||
                reportApiPath.equals("/internal-usr-mgmt-svc/api/v1/internal/authorization/user-info") ||
                reportApiPath.equals("/internal-usr-mgmt-svc/api/v1/internal/authorization/posting") ||
                reportApiPath.equals("/internal-usr-mgmt-svc/api/v1/internal-usr-mgmt-svc/internal-pics-user/chg-case-ref") ||
                reportApiPath.equals("/internal-usr-mgmt-svc/api/v1/internal/authorization/dp-login")||
                reportApiPath.equals("/internal-usr-mgmt-svc/api/v1/internal/authorization/non-pics-login")
//      || reportApiPath.equals("/api/v1/download-svc/str-attachment/download")
        ){
            logger.debug("skip token checking");
        }else {
            try {
                username = JwtUtil.getUsernameFromToken(jwtToken);
            } catch (IllegalArgumentException e) {
                System.out.println("Unable to get JWT Token");
            } catch (ExpiredJwtException e) {
                System.out.println("JWT Token has expired");
            } catch (SignatureException e) {
                System.out.println("Invalid Token");
            }
        }

        logger.info("after validate claim");
        logger.info(username);

        if (StringUtils.isEmpty(username)) {
            chain.doFilter(request, response);
            return;
        }


        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

            UserDetails userDetails = new User(username, "INTERNAL", new ArrayList<>());

            UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(
                    userDetails, null, userDetails.getAuthorities());
            usernamePasswordAuthenticationToken
                    .setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            // After setting the Authentication in the context, we specify
            // that the current user is authenticated. So it passes the
            // Spring Security Configurations successfully.
            SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
        }
        chain.doFilter(request, response);
    }
}
