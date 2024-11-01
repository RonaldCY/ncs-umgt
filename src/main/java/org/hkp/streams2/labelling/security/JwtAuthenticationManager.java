package org.hkp.streams2.labelling.security;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;

public class JwtAuthenticationManager  {

    private final Logger logger = LoggerFactory.getLogger(JwtAuthenticationManager.class);

    public Authentication authenticate(Authentication authentication) throws AuthenticationException {

        logger.info("JwtAuthenticationManager : ");
        logger.info(authentication.getPrincipal() != null? authentication.getPrincipal().toString(): " null principal");
        logger.info(authentication.getCredentials() != null? authentication.getCredentials().toString(): " null getCredentials");
        logger.info(authentication.getName() != null? authentication.getName().toString(): " null name");
        logger.info(authentication.getDetails() != null? authentication.getDetails().toString(): " null detail");
        logger.info("jwtAuthenticationManager isAuth : "+ authentication.isAuthenticated());
        logger.info("xxxxxxxxxxxxxxxxxxx : " + authentication.getCredentials());
        logger.info("xxxxxxxxxxxxxxxxxxx : " + authentication.getPrincipal());
        logger.info("xxxxxxxxxxxxxxxxxxx : " + authentication.getName());
        logger.info("xxxxxxxxxxxxxxxxxxx : " + authentication.getDetails());
        logger.info("xxxxxxxxxxxxxxxxxxx : " + authentication.getAuthorities());
        return authentication;
    }
}
