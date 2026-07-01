package com.example.connectingyou.exception;

import com.example.connectingyou.response.ErrorResponse;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.DisabledException;
import org.springframework.web.HttpMediaTypeNotAcceptableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(RefreshTokenExpiredException.class)
  public ResponseEntity<ErrorResponse> refreshTokenExpiredException(
      RefreshTokenExpiredException ex) {

    ErrorResponse errorResponse = new ErrorResponse();

    errorResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
    errorResponse.setDateTime(LocalDateTime.now());
    errorResponse.setMessage(ex.getMessage());

    return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler(DisabledException.class)
  public ResponseEntity<ErrorResponse> disabledException(DisabledException ex) {

    ErrorResponse errorResponse = new ErrorResponse();

    errorResponse.setStatusCode(HttpStatus.FORBIDDEN.value());
    errorResponse.setDateTime(LocalDateTime.now());
    errorResponse.setMessage(ex.getLocalizedMessage());

    return new ResponseEntity<>(errorResponse, HttpStatus.FORBIDDEN);
  }

  @ExceptionHandler(UserNotFoundException.class)
  public ResponseEntity<ErrorResponse> userNotFoundException(UserNotFoundException ex) {

    ErrorResponse errorResponse = new ErrorResponse();

    errorResponse.setStatusCode(HttpStatus.NOT_FOUND.value());
    errorResponse.setDateTime(LocalDateTime.now());
    errorResponse.setMessage(ex.getMessage());

    return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
  }

  @ExceptionHandler(AuthenticationException.class)
  public ResponseEntity<ErrorResponse> authenticationException(AuthenticationException ex) {

    ErrorResponse errorResponse = new ErrorResponse();

    errorResponse.setStatusCode(HttpStatus.UNAUTHORIZED.value());
    errorResponse.setDateTime(LocalDateTime.now());
    errorResponse.setMessage(ex.getMessage());

    return new ResponseEntity<>(errorResponse, HttpStatus.UNAUTHORIZED);
  }

  @ExceptionHandler(EmailSendingFailureException.class)
  public ResponseEntity<ErrorResponse> emailSendingFailureException(
      EmailSendingFailureException ex) {

    ErrorResponse errorResponse = new ErrorResponse();

    errorResponse.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
    errorResponse.setDateTime(LocalDateTime.now());
    errorResponse.setMessage(ex.getMessage());

    return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
  }

  @ExceptionHandler(InvalidRoleException.class)
  public ResponseEntity<ErrorResponse> invalidRoleException(InvalidRoleException ex) {

    ErrorResponse errorResponse = new ErrorResponse();

    errorResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
    errorResponse.setDateTime(LocalDateTime.now());
    errorResponse.setMessage(ex.getMessage());

    return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler(IncorrectPasswordException.class)
  public ResponseEntity<ErrorResponse> incorrectPasswordException(IncorrectPasswordException ex) {

    ErrorResponse errorResponse = new ErrorResponse();

    errorResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
    errorResponse.setDateTime(LocalDateTime.now());
    errorResponse.setMessage(ex.getMessage());

    return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler(InvalidInvitationException.class)
  public ResponseEntity<ErrorResponse> invalidInvitationException(InvalidInvitationException ex) {

    ErrorResponse errorResponse = new ErrorResponse();

    errorResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
    errorResponse.setDateTime(LocalDateTime.now());
    errorResponse.setMessage(ex.getMessage());

    return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler(NotFoundException.class)
  public ResponseEntity<ErrorResponse> notFoundException(NotFoundException ex) {

    ErrorResponse errorResponse = new ErrorResponse();

    errorResponse.setStatusCode(HttpStatus.NOT_FOUND.value());
    errorResponse.setDateTime(LocalDateTime.now());
    errorResponse.setMessage(ex.getMessage());

    return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
  }

  @ExceptionHandler(JwtException.class)
  public ResponseEntity<ErrorResponse> JwtException(JwtException ex) {

    ErrorResponse errorResponse = new ErrorResponse();

    errorResponse.setStatusCode(HttpStatus.UNAUTHORIZED.value());
    errorResponse.setDateTime(LocalDateTime.now());
    errorResponse.setMessage(ex.getMessage());

    return new ResponseEntity<>(errorResponse, HttpStatus.UNAUTHORIZED);
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<Map<String, String>> handleValidationException(
      MethodArgumentNotValidException e) {
    Map<String, String> errors = new HashMap<>();
    e.getBindingResult()
        .getFieldErrors()
        .forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
    return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler(AuthorizationException.class)
  public ResponseEntity<ErrorResponse> authorizationException(AuthorizationException ex) {

    ErrorResponse errorResponse = new ErrorResponse();

    errorResponse.setStatusCode(HttpStatus.FORBIDDEN.value());
    errorResponse.setDateTime(LocalDateTime.now());
    errorResponse.setMessage(ex.getMessage());

    return new ResponseEntity<>(errorResponse, HttpStatus.FORBIDDEN);
  }

  @ExceptionHandler(SQLException.class)
  public ResponseEntity<ErrorResponse> SQLException(SQLException ex) {

    ErrorResponse errorResponse = new ErrorResponse();

    errorResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
    errorResponse.setDateTime(LocalDateTime.now());
    errorResponse.setMessage(ex.getMessage());

    return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler(InvalidRequestException.class)
  public ResponseEntity<ErrorResponse> invalidRequestException(InvalidRequestException ex) {

    ErrorResponse errorResponse = new ErrorResponse();

    errorResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
    errorResponse.setDateTime(LocalDateTime.now());
    errorResponse.setMessage(ex.getMessage());

    return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler(ServerSideException.class)
  public ResponseEntity<ErrorResponse> serverSideException(ServerSideException ex) {

    ErrorResponse errorResponse = new ErrorResponse();

    errorResponse.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
    errorResponse.setDateTime(LocalDateTime.now());
    errorResponse.setMessage(ex.getMessage());

    return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
  }

  @ExceptionHandler(HttpMediaTypeNotAcceptableException.class)
  @ResponseStatus(HttpStatus.NOT_ACCEPTABLE)
  String handleMediaTypeNotAcceptable(
      final HttpMediaTypeNotAcceptableException exception, final HttpServletRequest request) {
    return "acceptable MIME type:" + MediaType.APPLICATION_JSON_VALUE;
  }

  @ExceptionHandler(RuntimeException.class)
  public ResponseEntity<ErrorResponse> runtimeException(RuntimeException ex) {

    ErrorResponse errorResponse = new ErrorResponse();

    errorResponse.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
    errorResponse.setDateTime(LocalDateTime.now());
    errorResponse.setMessage(ex.getMessage());

    return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
  }
}
