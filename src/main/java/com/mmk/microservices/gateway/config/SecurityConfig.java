package com.mmk.microservices.gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    //http://localhost:8181/realms/spring-microservices-security-realm/.well-known/openid-configuration

    /*
        Client sends client_id and client_secret to get a JWT in OAuth 2.0
        Client Credentials Grant.
        This is mainly used for machine-to-machine (M2M) communication (no user involved)
    */


    private final String[] freeResourceUrls = {
            "/swagger-ui.html",
            "/swagger-ui/**",
            "/v1/api-docs/**",
            "/swagger-resources/**",
            "/api-docs/**",
            "/aggregate/**"
    };

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        return httpSecurity.authorizeHttpRequests(
                        authorizationManagerRequestMatcherRegistry
                                -> authorizationManagerRequestMatcherRegistry
                                .requestMatchers(freeResourceUrls)
                                .permitAll()
                                .anyRequest().authenticated())
                .oauth2ResourceServer(
                        httpSecurityOAuth2ResourceServerConfigurer
                                -> httpSecurityOAuth2ResourceServerConfigurer.jwt(Customizer.withDefaults()))
                .build();
    }

}
