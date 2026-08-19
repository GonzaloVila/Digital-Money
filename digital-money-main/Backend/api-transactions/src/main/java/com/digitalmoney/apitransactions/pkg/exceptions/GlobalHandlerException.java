package com.digitalmoney.apitransactions.pkg.exceptions;
import com.digitalmoney.apitransactions.internal.domains.web.WebResponse;
import feign.FeignException;
import lombok.extern.log4j.Log4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import javax.persistence.EntityNotFoundException;
import java.net.BindException;

@ControllerAdvice
@Log4j
public class GlobalHandlerException extends ResponseEntityExceptionHandler {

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

    @ExceptionHandler(value = {ResourceNotFoundException.class, EntityNotFoundException.class})
    public ResponseEntity<?> ResourceNotFoundException(Exception e) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        return WebResponse.error(status, e.getMessage(), null);
    }

    @ExceptionHandler(ResourceAlreadyExistsException.class)
    public ResponseEntity<?> conflictException(ResourceAlreadyExistsException e) {
        return WebResponse.error(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<?> unauthorizedException(UnauthorizedException e) {
        return WebResponse.error(HttpStatus.UNAUTHORIZED, e.getMessage());
    }

    @ExceptionHandler(InsufficientFundsException.class)
    public ResponseEntity<?> insufficientFundsException(InsufficientFundsException e) {
        return WebResponse.error(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler(UnprocessableEntityException.class)
    public ResponseEntity<?> unprocessableEntity(UnprocessableEntityException e) {
        return WebResponse.error(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler(DebinException.class)
    public ResponseEntity<?> debinException(DebinException e) {
        return WebResponse.error(HttpStatus.BAD_REQUEST, e.getMessage());
    }

}
