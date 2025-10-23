package org.hkp.streams2.base.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.*;
import org.springframework.security.web.header.Header;
import org.springframework.security.web.header.writers.CrossOriginResourcePolicyHeaderWriter;
import org.springframework.security.web.header.writers.StaticHeadersWriter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

@Configuration
public class JWTSecurityConfig {

    @Autowired
    private JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;

    @Autowired
    private UserDaoDetailsService detailsService;

    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http.cors((corsConfigurer -> {
                    corsConfigurer.configure(http);
                })).csrf((httpSecurityCsrfConfigurer -> {
                    httpSecurityCsrfConfigurer.disable();
                }))
                .headers(headers ->
                        headers
                                .crossOriginResourcePolicy(corp -> corp.policy(CrossOriginResourcePolicyHeaderWriter.CrossOriginResourcePolicy.CROSS_ORIGIN))
                                .contentSecurityPolicy(csp -> csp.policyDirectives(
                                        "default-src 'self'; " +
                                                "script-src 'self' 'unsafe-inline'; " +
                                                "style-src 'self' 'unsafe-inline'; " +
                                                "img-src 'self' data: blob: *; " +  // ← THIS IS THE KEY FIX
                                                "connect-src 'self' *; " +
                                                "font-src 'self'; " +
                                                "object-src 'none'; " +
                                                "media-src 'self'; " +
                                                "frame-src 'none'"
                                ))
                )
                .authorizeHttpRequests((authorize) -> {
                    authorize
                            .anyRequest().permitAll();
//                            .requestMatchers("/api/v1/internal/authorization/**").permitAll()
//                            .requestMatchers("/api/v1/internal/authorization/login").permitAll()
//                            .requestMatchers("/api/v1/internal/authorization/dpToken/generate").permitAll()
//                            .requestMatchers("/api/v1/internal/authorization/postings").permitAll()
//                            .requestMatchers("/api/v1/internal/authorization/dp-login").permitAll()
//                            .anyRequest().authenticated();
                })
                .exceptionHandling((exception) -> exception.authenticationEntryPoint(jwtAuthenticationEntryPoint))
                .sessionManagement((manager) -> manager.sessionCreationPolicy(SessionCreationPolicy.STATELESS));


        http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationSuccessHandler successHandler() {
        SimpleUrlAuthenticationSuccessHandler handler = new SimpleUrlAuthenticationSuccessHandler();
        handler.setUseReferer(true);
        return handler;
    }

    @Bean
    CorsConfigurationSource corsConfigurationSource()
    {
        System.out.println("xxxxxxxxxxxxxxxxxxxxxxxx");
        System.out.println("corsConfigurationSource");
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOriginPatterns(
                Arrays.asList("*"));
        configuration.setAllowedMethods(Arrays.asList("*"));
        configuration.setAllowedHeaders(Arrays.asList("authorization", "content-type", "x-auth-token","accId","accName","accUi","loginType"));
        configuration.setExposedHeaders(Arrays.asList("x-auth-token"));
        configuration.setAllowCredentials(true);
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

}

