package com.StudentManagement.Backend.exception;

import com.StudentManagement.Backend.dto.ErrorMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.nio.file.AccessDeniedException;

@RestControllerAdvice
public class ConfigExceptionHandler {

    @ExceptionHandler(AppException.class)
    public ResponseEntity<ErrorMessage> handleAppException(AppException e){
        ErrorMessage errorMessage = ErrorMessage.builder()
                .errorMessage(e.getMessage())
                .status(HttpStatus.BAD_REQUEST.toString())
                .build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorMessage);
    }
    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<ErrorMessage> handleUserNotFoundException(UsernameNotFoundException e){
        ErrorMessage errorMessage = ErrorMessage.builder()
                .errorMessage(e.getMessage())
                .status(HttpStatus.UNAUTHORIZED.toString())
                .build();
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorMessage);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorMessage> handleBadCredentialsException(BadCredentialsException e) {
        ErrorMessage errorMessage = ErrorMessage.builder()
                .errorMessage(e.getMessage())
                .status(HttpStatus.UNAUTHORIZED.toString())
                .build();
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorMessage);
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ErrorMessage> handleAuthentication(AuthenticationException ex) {
        ErrorMessage errorMessage = ErrorMessage.builder()
                .errorMessage(ex.getMessage())
                .status(HttpStatus.UNAUTHORIZED.toString())
                .build();
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorMessage);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorMessage> handleAccessDenied(AccessDeniedException ex) {
        ErrorMessage errorMessage = ErrorMessage.builder()
                .errorMessage(ex.getMessage())
                .status(HttpStatus.UNAUTHORIZED.toString())
                .build();
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorMessage);
    }

    @ExceptionHandler(AuthorizationDeniedException.class)
    public ResponseEntity<ErrorMessage> handleAuthorizationDeniedException(AuthorizationDeniedException ex) {
        ErrorMessage errorMessage = ErrorMessage.builder()
                .errorMessage(ex.getMessage())
                .status(HttpStatus.UNAUTHORIZED.toString())
                .build();
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorMessage);
    }
}
