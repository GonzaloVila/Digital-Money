package com.digitalmoney.apitransactions.pkg.feign;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;

@Component
public class FeignInterceptor implements RequestInterceptor {

    private final String AUTHORIZATION_HEADER = "Authorization";

    private final String SESKA_TOKEN_HEADER = "seska-token";

    @Value("${digital-money.security.seska-token}")
    private String SESKA_TOKEN;

    private final String TOKEN_TYPE = "Bearer";

    @Override
    public void apply(RequestTemplate requestTemplate) {
        String token = getAccessToken();
        if (token != null) {
            requestTemplate.header(AUTHORIZATION_HEADER, String.format("%s %s", TOKEN_TYPE, token));
        }
        requestTemplate.header(SESKA_TOKEN_HEADER, SESKA_TOKEN);
    }

    private String getAccessToken() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        try {
            return ((JwtAuthenticationToken) authentication).getToken().getTokenValue();
        } catch (Exception e) {
            return null;
        }
    }
}