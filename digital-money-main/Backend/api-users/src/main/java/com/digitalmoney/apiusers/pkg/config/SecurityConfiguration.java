package com.digitalmoney.apiusers.pkg.config;

import com.digitalmoney.apiusers.internal.keycloak.KeyCloakGrantedAuthoritiesConverter;
import com.digitalmoney.apiusers.pkg.filters.TokenParamFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.session.ConcurrentSessionFilter;

@Configuration
@EnableGlobalMethodSecurity(securedEnabled = true, prePostEnabled = true)
public class SecurityConfiguration {


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        JwtAuthenticationConverter jwtAuthenticationConverter = new JwtAuthenticationConverter();
        jwtAuthenticationConverter.setJwtGrantedAuthoritiesConverter(new KeyCloakGrantedAuthoritiesConverter());

        http.authorizeHttpRequests()
                .antMatchers("/users/health").permitAll()
                .antMatchers("/users/sign-up").permitAll()
                .antMatchers("/users/login").permitAll()
                .antMatchers("/users/forgot-password").permitAll()
                .antMatchers("/users/logout").authenticated()
                .antMatchers("/users/verify-email").authenticated()
                .antMatchers("/users/reset-password").authenticated()
                .and()
                .addFilterAfter(new TokenParamFilter(), ConcurrentSessionFilter.class)
                .oauth2ResourceServer()
                .jwt()
                .jwtAuthenticationConverter(jwtAuthenticationConverter);

        http.csrf().disable();

        return http.build();
    }
}
