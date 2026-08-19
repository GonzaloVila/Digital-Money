package com.digitalmoney.apicards.pkg.config;

import com.digitalmoney.apicards.pkg.keycloak.KeyCloakGrantedAuthoritiesConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableGlobalMethodSecurity(securedEnabled = true, prePostEnabled = true)
public class SecurityConfiguration {


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        JwtAuthenticationConverter jwtAuthenticationConverter = new JwtAuthenticationConverter();
        jwtAuthenticationConverter.setJwtGrantedAuthoritiesConverter(new KeyCloakGrantedAuthoritiesConverter());

        http.authorizeHttpRequests()
                .antMatchers("/cards/health").permitAll()
                .antMatchers("/cards/all").authenticated()
                .antMatchers("/cards/create").authenticated()
                .antMatchers("/cards/delete").authenticated()
                .antMatchers("/cards/card").authenticated()
                .and()
                .oauth2ResourceServer()
                .jwt()
                .jwtAuthenticationConverter(jwtAuthenticationConverter);

        http.csrf().disable();

        return http.build();
    }
}
