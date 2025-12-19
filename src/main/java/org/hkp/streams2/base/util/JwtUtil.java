package org.hkp.streams2.base.util;

import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil implements Serializable {

    private static final Logger logger = LoggerFactory.getLogger(JwtUtil.class);
    private static final long serialVersionUID = -2550185165626007488L;
    public static final long JWT_TOKEN_VALIDITY = 12 * 60 * 60;
    public static final long OTP_JWT_TOKEN_VALIDITY = 60 * 60;

    // instance fields receive decrypted values from Spring / jasypt
    @Value("${jwt.secret:}")
    private String jwtSecretInstance;

    @Value("${otp.secret:}")
    private String otpSecretInstance;

    @Value("${dp.secret:}")
    private String dpSecretInstance;

    // static copies used by static methods
    private static String secret;
    private static String otpTokenSecret;
    private static String dpTokenSecret;

    @PostConstruct
    private void init() {
        secret = jwtSecretInstance;
        otpTokenSecret = otpSecretInstance;
        dpTokenSecret = dpSecretInstance;
        logger.info("JwtUtil initialized - dpSecret set: {}", dpTokenSecret != null && !dpTokenSecret.isBlank());
    }

    private static Key keyFrom(String secretStr) {
        if (secretStr == null || secretStr.isBlank()) {
            throw new IllegalStateException("JWT secret is not configured");
        }
        // Always use UTF-8 bytes to match old signWith behavior
        return Keys.hmacShaKeyFor(secretStr.getBytes(StandardCharsets.UTF_8));
    }

    public static String getUsernameFromToken(String token) {
        logger.info("getUsernameFromToken : {}", token);
        return getClaimFromToken(token, Claims::getSubject);
    }

    public static String getUsernameFromOTPToken(String token) {
        logger.info("getUsernameFromOTPToken : {}", token);
        return getClaimFromOTPToken(token, Claims::getSubject);
    }

    public static String getUsernameFromDpToken(String token) {
        logger.info("getUsernameFromDpToken : {}", token);
        Claims claims = getAllClaimsFromDPToken(token);
        Object ui = claims.get("ui");
        return ui != null ? ui.toString() : claims.getSubject();
    }

    public static <T> T getClaimFromToken(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = getAllClaimsFromToken(token);
        return claimsResolver.apply(claims);
    }

    public static <T> T getClaimFromOTPToken(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = getAllClaimsFromOTPToken(token);
        return claimsResolver.apply(claims);
    }

    public static <T> T getClaimFromDpToken(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = getAllClaimsFromDPToken(token);
        return claimsResolver.apply(claims);
    }

    public static Claims getAllClaimsFromToken(String token) {
        Jws<Claims> jws = Jwts.parser()
                .setSigningKey(keyFrom(secret))
                .build()
                .parseClaimsJws(token);
        return jws.getBody();
    }

    public static Claims getAllClaimsFromOTPToken(String token) {
        Jws<Claims> jws = Jwts.parser()
                .setSigningKey(keyFrom(otpTokenSecret))
                .build()
                .parseClaimsJws(token);
        return jws.getBody();
    }

    public static Claims getAllClaimsFromDPToken(String token) {
        Jws<Claims> jws = Jwts.parser()
                .setSigningKey(keyFrom(dpTokenSecret))
                .build()
                .parseClaimsJws(token);
        return jws.getBody();
    }

    public static Date getExpirationDateFromToken(String token) {
        return getClaimFromToken(token, Claims::getExpiration);
    }

    private static Boolean isTokenExpired(String token) {
        final Date expiration = getExpirationDateFromToken(token);
        return expiration.before(new Date());
    }

    public static String generateTokenForOTP(String username){
        Map<String, Object> claims = new HashMap<>();
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + OTP_JWT_TOKEN_VALIDITY * 1000))
                .signWith(keyFrom(otpTokenSecret), SignatureAlgorithm.HS512)
                .compact();
    }

    public static String generateTokenForDp(String accId){
        Map<String, Object> claims = new HashMap<>();
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(accId)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + JWT_TOKEN_VALIDITY * 1000))
                .signWith(keyFrom(dpTokenSecret), SignatureAlgorithm.HS512)
                .compact();
    }

    public static String generateTokenForDp(String accId, String loginType, String accUi){
        Map<String, Object> claims = new HashMap<>();
        claims.put("loginType", loginType);
        claims.put("ui", accUi);
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(accId)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + JWT_TOKEN_VALIDITY * 1000))
                .signWith(keyFrom(dpTokenSecret), SignatureAlgorithm.HS512)
                .compact();
    }

    public static String generateTokenForInternal(String akPost, String ui, String loginType){
        Map<String, Object> claims = new HashMap<>();
        claims.put("ui", ui);
        claims.put("loginType", loginType);
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(akPost)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + JWT_TOKEN_VALIDITY * 1000))
                .signWith(keyFrom(secret), SignatureAlgorithm.HS512)
                .compact();
    }

    public static Boolean validateToken(String token, UserDetails userDetails) {
        final String username = getUsernameFromToken(token);
        return (username != null && username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    public static String getLoginTypeFromDpToken(String token) {
        Claims claims = getAllClaimsFromDPToken(token);
        return claims.get("loginType", String.class);
    }
}
