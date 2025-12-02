package co.mil.fac.cetad.app.infrastructure.exception;

import co.mil.fac.cetad.app.domain.exception.BadRequestException;
import co.mil.fac.cetad.app.domain.exception.InternalServerErrorException;
import co.mil.fac.cetad.app.domain.exception.InvalidTokenException;
import co.mil.fac.cetad.app.domain.exception.NotFoundException;
import co.mil.fac.cetad.app.infrastructure.dto.ErrorDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

import static co.mil.fac.cetad.app.infrastructure.constant.Messages.*;

@RestControllerAdvice(basePackages = "co.mil.fac.cetad.app.controller")
@Slf4j
public class RestExceptionHandler {

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler({NotFoundException.class})
    public ResponseEntity<ErrorDTO> handleNotFoundException(NotFoundException e) {
        log.warn(EXCEPTION_HANDLER_NOT_FOUND, e.getMessage());
        return getErrorDTO(HttpStatus.NOT_FOUND, e);
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler({BadRequestException.class})
    public ResponseEntity<ErrorDTO> handleBadRequestException(BadRequestException e) {
        log.warn(EXCEPTION_HANDLER_BAD_REQUEST, e.getMessage());
        return getErrorDTO(HttpStatus.BAD_REQUEST, e);
    }

    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    @ExceptionHandler({InvalidTokenException.class})
    public ResponseEntity<ErrorDTO> handleInvalidTokenException(InvalidTokenException e) {
        log.warn(EXCEPTION_HANDLER_INVALID_TOKEN, e.getMessage());
        return getErrorDTO(HttpStatus.UNAUTHORIZED, e);
    }

    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    @ExceptionHandler({BadCredentialsException.class, UsernameNotFoundException.class})
    public ResponseEntity<ErrorDTO> handleAuthenticationException(Exception e) {
        log.warn("Error de autenticación: {}", e.getMessage());
        return getErrorDTO(HttpStatus.UNAUTHORIZED, e);
    }

    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    @ExceptionHandler({AccessDeniedException.class})
    public ResponseEntity<ErrorDTO> handleAccessDeniedException(AccessDeniedException e) {
        log.warn("Acceso denegado: {}", e.getMessage());
        ErrorDTO errorDTO = ErrorDTO.builder()
                .error(HttpStatus.UNAUTHORIZED.getReasonPhrase())
                .status(HttpStatus.UNAUTHORIZED.value())
                .message("Acceso denegado. Se requiere un token JWT válido.")
                .date(LocalDateTime.now())
                .build();
        return new ResponseEntity<>(errorDTO, HttpStatus.UNAUTHORIZED);
    }

    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    @ExceptionHandler({AuthenticationException.class})
    public ResponseEntity<ErrorDTO> handleAuthenticationException(AuthenticationException e) {
        log.warn("Error de autenticación: {}", e.getMessage());
        ErrorDTO errorDTO = ErrorDTO.builder()
                .error(HttpStatus.UNAUTHORIZED.getReasonPhrase())
                .status(HttpStatus.UNAUTHORIZED.value())
                .message("Acceso denegado. Se requiere un token JWT válido.")
                .date(LocalDateTime.now())
                .build();
        return new ResponseEntity<>(errorDTO, HttpStatus.UNAUTHORIZED);
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler({RuntimeException.class})
    public ResponseEntity<ErrorDTO> handleRuntimeException(RuntimeException e) {
        if (e instanceof AccessDeniedException || e instanceof AuthenticationException) {
            throw e;
        }
        log.warn("Error de runtime: {}", e.getMessage());
        return getErrorDTO(HttpStatus.BAD_REQUEST, e);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDTO> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
        log.warn("Error de validación: {}", ex.getMessage());
        StringBuilder errorMessage = new StringBuilder("Errores de validación: ");
        ex.getBindingResult().getFieldErrors().forEach(error -> 
            errorMessage.append(error.getField()).append(" - ").append(error.getDefaultMessage()).append("; ")
        );
        ErrorDTO errorDTO = ErrorDTO.builder()
                .error(HttpStatus.BAD_REQUEST.getReasonPhrase())
                .status(HttpStatus.BAD_REQUEST.value())
                .message(errorMessage.toString())
                .date(LocalDateTime.now())
                .build();
        return new ResponseEntity<>(errorDTO, HttpStatus.BAD_REQUEST);
    }

    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler({InternalServerErrorException.class})
    public ResponseEntity<ErrorDTO> handleInternalServerErrorException(InternalServerErrorException e) {
        log.error(EXCEPTION_HANDLER_INTERNAL_ERROR, e.getMessage(), e);
        return getErrorDTO(HttpStatus.INTERNAL_SERVER_ERROR, e);
    }

    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler({org.springframework.dao.DataAccessException.class})
    public ResponseEntity<ErrorDTO> handleDataAccessException(org.springframework.dao.DataAccessException e) {
        log.error(EXCEPTION_HANDLER_DATA_ACCESS, e.getMessage(), e);
        ErrorDTO errorDTO = ErrorDTO.builder()
                .error(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase())
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .message(EXCEPTION_HANDLER_DATA_ACCESS_MESSAGE)
                .date(LocalDateTime.now())
                .build();
        return new ResponseEntity<>(errorDTO, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler({Exception.class})
    public ResponseEntity<ErrorDTO> handleGeneralException(Exception e) {
        log.error(EXCEPTION_HANDLER_UNEXPECTED, e.getMessage(), e);
        ErrorDTO errorRq = ErrorDTO.getErrorDto(
                HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(), 
                EXCEPTION_HANDLER_UNEXPECTED_MESSAGE,
                HttpStatus.INTERNAL_SERVER_ERROR.value());
        return new ResponseEntity<>(errorRq, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    private ResponseEntity<ErrorDTO> getErrorDTO(HttpStatus httpStatus, Exception e) {
        final ErrorDTO errorDTO = ErrorDTO.builder()
                .error(httpStatus.getReasonPhrase())
                .status(httpStatus.value())
                .message(e.getMessage())
                .date(LocalDateTime.now())
                .build();
        return new ResponseEntity<>(errorDTO, httpStatus);
    }
}

