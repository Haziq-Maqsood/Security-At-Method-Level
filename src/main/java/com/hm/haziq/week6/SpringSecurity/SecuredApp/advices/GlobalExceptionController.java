package com.hm.haziq.week6.SpringSecurity.SecuredApp.advices;


import com.hm.haziq.week6.SpringSecurity.SecuredApp.Exceptions.ResourceNotFoundException;
import io.jsonwebtoken.JwtException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import org.springframework.security.core.AuthenticationException;

import org.springframework.security.access.AccessDeniedException;
import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionController {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<APIResponse<?>> elementNotFound(ResourceNotFoundException exception) {
        APIError apiError = APIError.builder()
                .httpStatus(HttpStatus.NOT_FOUND)
                .message(exception.getMessage())
                .build();
        return APIResponseBuild(apiError);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<APIResponse<?>> internalServerError(Exception exception) {
        APIError apiError = APIError.builder()
                .httpStatus(HttpStatus.INTERNAL_SERVER_ERROR)
                .message(exception.getMessage())
                .build();
        return APIResponseBuild(apiError);

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<APIResponse<?>> methodArgument(MethodArgumentNotValidException exception) {
        List<String> errors = exception.
                getBindingResult().getAllErrors()
                .stream()
                .map(error -> error.getDefaultMessage())
                .collect(Collectors.toList());
        APIError apiError = APIError.builder()
                .httpStatus(HttpStatus.BAD_REQUEST)
                .message("Input Validation Errors")
                .subErrors(errors)
                .build();
        return APIResponseBuild(apiError);
    }


    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<APIError> authentication(AuthenticationException exception) {
        APIError apiError = new APIError(exception.getLocalizedMessage(), HttpStatus.UNAUTHORIZED);
        return new ResponseEntity<>(apiError, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(JwtException.class)
    public ResponseEntity<APIError> JWTAuthenticationHandlerException(JwtException exception) {
        APIError apiError = new APIError(exception.getLocalizedMessage(), HttpStatus.UNAUTHORIZED);
        return new ResponseEntity<>(apiError, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<APIError> handlerExceptionDenied(AccessDeniedException exception) {
        APIError apiError = new APIError(exception.getLocalizedMessage(), HttpStatus.FORBIDDEN);
        return new ResponseEntity<>(apiError, HttpStatus.FORBIDDEN);
    }

    private ResponseEntity<APIResponse<?>> APIResponseBuild(APIError apiError) {
        return new ResponseEntity<>(new APIResponse<>(apiError), apiError.getHttpStatus());
    }


}
