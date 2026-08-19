package com.digitalmoney.apicards.pkg.exceptions;
import com.digitalmoney.apicards.internal.domains.web.WebResponse;
import feign.FeignException;
import lombok.extern.log4j.Log4j;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.net.BindException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@ControllerAdvice
@Log4j
public class GlobalHandlerException extends ResponseEntityExceptionHandler {

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers,
                                                                  HttpStatus status, WebRequest request) {
        Map<String, List<String>> body = new HashMap<>();
        List<String> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                .collect(Collectors.toList());
        body.put("errors", errors);
        return (ResponseEntity<Object>) WebResponse.error(HttpStatus.BAD_REQUEST, body.toString());
    }

    @ExceptionHandler(value = {FeignClientException.class, FeignException.class})
    public ResponseEntity<?> FeignClientException(Exception e) {
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
        return WebResponse.error(status, e.getMessage(), e.getStackTrace());
    }

    @ExceptionHandler(NumberFormatException.class)
    public ResponseEntity<?> NumberFormatException(NumberFormatException e) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        return WebResponse.error(status, e.getMessage(), null);
    }

    @ExceptionHandler(BindException.class)
    public ResponseEntity<?> BindException(BindException e) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        return WebResponse.error(status, e.getMessage(), null);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<?> BadRequestException(BadRequestException e) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        return WebResponse.error(status, e.getMessage(), null);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<?> ResourceNotFoundException(ResourceNotFoundException e) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        return WebResponse.error(status, e.getMessage(), null);
    }

    @ExceptionHandler(ResourceAlreadyExistsException.class)
    public ResponseEntity conflictException(ResourceAlreadyExistsException e) {
        return WebResponse.error(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<?> unauthorizedException(UnauthorizedException e) {
        return WebResponse.error(HttpStatus.UNAUTHORIZED, e.getMessage());
    }

}
