package com.digitalmoney.apiusers.pkg.exceptions;


import com.digitalmoney.apiusers.internal.domains.web.WebResponse;
import lombok.extern.log4j.Log4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import javax.ws.rs.WebApplicationException;


@ControllerAdvice
@Log4j
public class GlobalHandlerException {

    @ExceptionHandler(KeycloakServiceException.class)
    public ResponseEntity keycloackServiceException(KeycloakServiceException e) {
        return WebResponse.error(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage(), e.getStackTrace());
    }

    @ExceptionHandler(WebApplicationException.class)
    public ResponseEntity webApplicationException(WebApplicationException e) {
        return WebResponse.error(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity unauthorizedException(UnauthorizedException e) {
        return WebResponse.error(HttpStatus.UNAUTHORIZED, e.getMessage());
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity badRequestException(HttpMessageNotReadableException e) {
        return WebResponse.error(HttpStatus.BAD_REQUEST, e.getMessage().split(";")[0]);
    }

    @ExceptionHandler(MissingRequestHeaderException.class)
    public ResponseEntity badRequestException(MissingRequestHeaderException e) {
        return WebResponse.error(HttpStatus.BAD_REQUEST, e.getMessage());
    }

    @ExceptionHandler(InvalidHeaderException.class )
    public ResponseEntity badRequestException(InvalidHeaderException e) {
        return WebResponse.error(HttpStatus.BAD_REQUEST, e.getMessage());
    }

    @ExceptionHandler(PendingActionsException.class)
    public ResponseEntity badRequestException(PendingActionsException e) {
        return WebResponse.error(HttpStatus.BAD_REQUEST, e.getMessage());
    }

    @ExceptionHandler(UnprocessableEntityException.class)
    public ResponseEntity conflictException(UnprocessableEntityException e) {
        return WebResponse.error(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler(ResourceAlreadyExistsException.class)
    public ResponseEntity conflictException(ResourceAlreadyExistsException e) {
        return WebResponse.error(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity unprocessableEntityException(MethodArgumentNotValidException e) {
        return WebResponse.error(HttpStatus.CONFLICT, e.getBindingResult().getFieldError().getDefaultMessage());
    }

    @ExceptionHandler(InternalServerException.class )
    public ResponseEntity internalServerException(Exception e) {
        return WebResponse.error(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
    }

}
