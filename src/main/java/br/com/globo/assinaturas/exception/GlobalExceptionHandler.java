package br.com.globo.assinaturas.exception;


import br.com.globo.assinaturas.dto.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();

        for (FieldError field : ex.getBindingResult().getFieldErrors()) {
            errors.put(field.getField(), field.getDefaultMessage());
        }

        log.error("Erro inesperado", ex);

        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(UsuarioJaExistenteException.class)
    public ResponseEntity<ErrorResponse> handleException(UsuarioJaExistenteException ex, HttpServletRequest request) {
        ErrorResponse error = new ErrorResponse(ex.getMensagem(), HttpStatus.UNPROCESSABLE_ENTITY.toString());
        log.error("Erro inesperado - {}", ex.getMensagem());
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(error);
    }

    @ExceptionHandler(AssinaturaJaExistenteException.class)
    public ResponseEntity<ErrorResponse> handleException(AssinaturaJaExistenteException ex, HttpServletRequest request) {
        ErrorResponse error = new ErrorResponse(ex.getMensagem(), HttpStatus.UNPROCESSABLE_ENTITY.toString());
        log.error("Erro inesperado - {}", ex.getMensagem());
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(error);
    }

    @ExceptionHandler(AssinaturaNaoExistenteException.class)
    public ResponseEntity<ErrorResponse> handleException(AssinaturaNaoExistenteException ex, HttpServletRequest request) {
        ErrorResponse error = new ErrorResponse(ex.getMensagem(), HttpStatus.NOT_FOUND.toString());
        log.error("Erro inesperado - {}", ex.getMensagem());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
}
