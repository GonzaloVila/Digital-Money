package com.digitalmoney.apiusers.internal.domains.web;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.http.*;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class KeycloakRequest {

    private String url;
    private HttpMethod method;
    private HttpHeaders headers;
    private MultiValueMap<String, String> body;
    private HttpEntity<MultiValueMap<String, String>> request;

    public static KeycloakRequest builder() {
        KeycloakRequest req = new KeycloakRequest();
        req.headers();
        req.body();
        return req;
    }

    public KeycloakRequest url(String url) {
        this.url = url;
        return this;
    }

    public KeycloakRequest method(HttpMethod method) {
        this.method = method;
        return this;
    }

    public KeycloakRequest headers() {
        this.headers = new HttpHeaders();
        this.headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        this.headers.setAccept(List.of(MediaType.ALL));
        return this;
    }

    public KeycloakRequest body() {
        this.body = new LinkedMultiValueMap<>();
        return this;
    }

    public KeycloakRequest addParam(String key, String value) {
        this.body.add(key, value);
        return this;
    }

    public KeycloakRequest build() {
        this.request = new HttpEntity<>(this.body, this.headers);
        return this;
    }

    public <T> ResponseEntity<T> exchange(RestTemplate restTemplate, Class<T> type) {
        build();
        return restTemplate.exchange(this.url, this.method, this.request, type);
    }
}
