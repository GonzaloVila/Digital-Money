package com.digitalmoney.apitransactions.internal.domains.web;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WebResponse {

    private Integer status;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String message;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Object data;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String trace;

    public static ResponseEntity<?> ok(HttpStatus status, Object body) {
        WebResponse response = WebResponse.builder().status(status.value()).build();
        if (body instanceof String) {
            response.message = (String) body;
        } else {
            response.data = body;
        }
        return ResponseEntity.ok(response);
    }

    public static ResponseEntity<?> ok(Object body) {
        return ok(HttpStatus.OK, body);
    }

    public static ResponseEntity<?> error(HttpStatus status, String message, StackTraceElement[] trace) {
        WebResponse response = WebResponse.builder().status(status.value()).message(message).build();
        if (trace != null) response.trace = Arrays.toString(trace);
        return ResponseEntity.status(status).body(response);
    }

    public static ResponseEntity<?> error(HttpStatus status, String message) {
        return error(status, message, null);
    }

}
