package com.digitalmoney.gatewayserver.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.oauth2.client.registration.ReactiveClientRegistrationRepository;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.security.web.server.authentication.logout.ServerLogoutSuccessHandler;
import org.springframework.web.server.WebSession;

import java.net.URI;

@RequiredArgsConstructor
@Configuration
public class SecurityConfig{

    private final ReactiveClientRegistrationRepository reactiveClientRegistrationRepository;

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) throws Exception {

        http.authorizeExchange()
//                .pathMatchers(HttpMethod.GET, "/users/health").permitAll()
//                .pathMatchers(HttpMethod.POST, "/users/sign-up").permitAll()
//                .pathMatchers(HttpMethod.POST, "/users/login").permitAll()
//                .pathMatchers(HttpMethod.GET, "/users/forgot-password").permitAll()
//                .pathMatchers(HttpMethod.GET, "/actuator/**").permitAll()
                .anyExchange()
                .permitAll()
                .and()
                .oauth2Login()
                .and()
                .logout()
                .logoutSuccessHandler(oidcLogoutSuccessHandler());

        http.csrf().disable();

        return http.build();
    }


    private ServerLogoutSuccessHandler oidcLogoutSuccessHandler() {
        return (exchange, authentication) -> {
            ServerHttpResponse response = exchange.getExchange().getResponse();
            response.setStatusCode(HttpStatus.FOUND);
            response.getHeaders().setLocation(URI.create("/login"));
            response.getCookies().remove("SESSION");
            return exchange.getExchange().getSession().flatMap(WebSession::invalidate);
        };
    }

}