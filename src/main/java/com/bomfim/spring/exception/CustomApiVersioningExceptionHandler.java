package com.bomfim.spring.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.accept.InvalidApiVersionException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class CustomApiVersioningExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(InvalidApiVersionException.class)
    public ResponseEntity<Object> handleInvalidApiVersionException(
            InvalidApiVersionException ex, WebRequest request) {
        HttpStatus customStatus = HttpStatus.NOT_FOUND;
        return new ResponseEntity<>(ex.getReason(), customStatus);
    }
}
