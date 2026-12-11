package dev.kelvyn.pulsedesk_api.core.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import dev.kelvyn.pulsedesk_api.core.exception.custom.InvalidStateTransitionException;
import dev.kelvyn.pulsedesk_api.core.exception.custom.NotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(value = NotFoundException.class)
    public ResponseEntity<ExceptionResponse> handleNotFoundException(NotFoundException ex){
        ExceptionResponse notFoundResponse = ExceptionResponse.builder()
        .message(ex.getMessage())
        .build();

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(notFoundResponse);
    }

    @ExceptionHandler(value = InvalidStateTransitionException.class)
    public ResponseEntity<ExceptionResponse> handleInvalidStateTransitionException(InvalidStateTransitionException ex){
        ExceptionResponse notFoundResponse = ExceptionResponse.builder()
        .message(ex.getMessage())
        .build();

        return ResponseEntity.status(HttpStatus.CONFLICT).body(notFoundResponse);
    }
}
