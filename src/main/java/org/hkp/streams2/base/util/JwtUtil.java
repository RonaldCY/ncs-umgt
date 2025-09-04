package org.hkp.streams2.base.util;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

//import org.hkp.streams2.intf.controller.LoginController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
@Component
public class JwtUtil implements Serializable {

    private static final Logger logger = LoggerFactory.getLogger(JwtUtil.class);


    private static final long serialVersionUID = -2550185165626007488L;

    public static final long JWT_TOKEN_VALIDITY = 12 * 60 * 60;
    private static String secret;
    @Value("${jwt.secret}")
    public void setSecret(String secret) {
        JwtUtil.secret = secret;
    }

    public static final long OTP_JWT_TOKEN_VALIDITY = 60 * 60;

    private static String otpTokenSecret;
    @Value("${otp.secret}")
    public void setOtpTokenSecret(String otpTokenSecret){ JwtUtil.otpTokenSecret = otpTokenSecret; }

    private static String dpTokenSecret;
    @Value("${dp.secret}")
    public void setDpTokenSecret(String dpTokenSecret){ JwtUtil.dpTokenSecret = dpTokenSecret; }

    public static String getUsernameFromOTPToken(String token) {
        logger.info("getUsernameFromToken : " + token);
        return getClaimFromOTPToken(token, Claims::getSubject);
    }

    public static String getUsernameFromDpToken(String token) {
        logger.info("getUsernameFromToken : " + token);
        return getClaimFromDpToken(token, Claims::getSubject);
    }

    public static String generateTokenForOTP(String username){
        logger.info("do Generate Token for OTP");

        Map<String, Object> claims = new HashMap<>();

        return Jwts.builder().setClaims(claims).setSubject(username).setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + OTP_JWT_TOKEN_VALIDITY * 1000))
                .signWith(SignatureAlgorithm.HS512, otpTokenSecret).compact();
    }

    public static <T> T getClaimFromOTPToken(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = getAllClaimsFromOTPToken(token);
        return claimsResolver.apply(claims);
    }

    public static <T> T getClaimFromDpToken(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = getAllClaimsFromDPToken(token);
        return claimsResolver.apply(claims);
    }

    public static Claims getAllClaimsFromDPToken(String token) {
        return Jwts.parser().setSigningKey(dpTokenSecret).build().parseClaimsJws(token).getBody();
    }

    public static Claims getAllClaimsFromOTPToken(String token) {
        return Jwts.parser().setSigningKey(otpTokenSecret).build().parseClaimsJws(token).getBody();
    }

    //retrieve username from jwt token
    public static String getUsernameFromToken(String token) {
        logger.info("getUsernameFromToken : " + token);
        return getClaimFromToken(token, Claims::getSubject);
    }

    //retrieve expiration date from jwt token
    public static Date getExpirationDateFromToken(String token) {
        return getClaimFromToken(token, Claims::getExpiration);
    }

    public static <T> T getClaimFromToken(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = getAllClaimsFromToken(token);
        return claimsResolver.apply(claims);
    }
    //for retrieveing any information from token we will need the secret key
    public static Claims getAllClaimsFromToken(String token) {
        return Jwts.parser().setSigningKey(secret).build().parseClaimsJws(token).getBody();
    }

    //check if the token has expired
    private static Boolean isTokenExpired(String token) {
        final Date expiration = getExpirationDateFromToken(token);
        return expiration.before(new Date());
    }

    public static String generateTokenForDp(String accId){
        logger.info("xxxxxxxxxxxxxxx generate token");
        Map<String, Object> claims = new HashMap<>();
//        claims.put("accId", accId);
        return Jwts.builder().setClaims(claims).setSubject(accId).setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + JWT_TOKEN_VALIDITY * 1000))
                .signWith(SignatureAlgorithm.HS512, dpTokenSecret).compact();
    }

    //generate token for user
    public static String generateTokenForInternal(String akPost, String ui, String loginType){
        logger.info("xxxxxxxxxxxxxxx generate token");
        Map<String, Object> claims = new HashMap<>();
        claims.put("ui", ui);
        claims.put("loginType", loginType);
        return Jwts.builder().setClaims(claims).setSubject(akPost).setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + JWT_TOKEN_VALIDITY * 1000))
                .signWith(SignatureAlgorithm.HS512, secret).compact();
    }
//    public static String generateToken(User user) {
//
//        logger.info("xxxxxxxxxxxxxxx generate token");
//        Map<String, Object> claims = new HashMap<>();
//        return doGenerateToken(claims, user.getUserName());
//    }

    //while creating the token -
    //1. Define  claims of the token, like Issuer, Expiration, Subject, and the ID
    //2. Sign the JWT using the HS512 algorithm and secret key.
    //3. According to JWS Compact Serialization(https://tools.ietf.org/html/draft-ietf-jose-json-web-signature-41#section-3.1)
    //   compaction of the JWT to a URL-safe string
    private static String doGenerateToken(Map<String, Object> claims, String subject) {
logger.info("do Generate Token");
        return Jwts.builder().setClaims(claims).setSubject(subject).setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + JWT_TOKEN_VALIDITY * 1000))
                .signWith(SignatureAlgorithm.HS512, secret).compact();
    }

    //validate token
    public static Boolean validateToken(String token, UserDetails userDetails) {
        final String username = getUsernameFromToken(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }
}