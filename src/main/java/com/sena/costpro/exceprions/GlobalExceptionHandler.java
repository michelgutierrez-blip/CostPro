package com.sena.costpro.exceprions;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;

import com.sena.costpro.exceprions.CustomExceptions.ReglaNegocioException;
import com.sena.costpro.exceprions.CustomExceptions.SolicitudInvalidaException;
import com.sena.costpro.exceprions.CustomExceptions.ValidacionMultipleException;

import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpServletRequest;

@RestController 
public class GlobalExceptionHandler {

    @ExceptionHandler(EntityNotFoundException.class)
        public ResponseEntity<ApiErrorResponse> manejarRecursoNoEncontrado(
                        EntityNotFoundException ex,
                        HttpServletRequest request) {

                return construirRespuesta(
                                HttpStatus.NOT_FOUND,
                                ex.getMessage(),
                                request);

        }


    @ExceptionHandler(IllegalArgumentException.class)
        public ResponseEntity<ApiErrorResponse> manejarArgumentoInvalido(
                        IllegalArgumentException ex,
                        HttpServletRequest request) {

                return construirRespuesta(
                                HttpStatus.BAD_REQUEST,
                                ex.getMessage(),
                                request);
        }

    @ExceptionHandler(RecursoNoEncontradoException.class)
        public ResponseEntity<ApiErrorResponse> manejarRecursoNoEncontrado(
                        RecursoNoEncontradoException ex,
                        HttpServletRequest request) {

                return construirRespuesta(
                                HttpStatus.NOT_FOUND,
                                ex.getMessage(),
                                request);
        }

    @ExceptionHandler(RecursoDuplicadoException.class)
        public ResponseEntity<ApiErrorResponse> manejarRecursoDuplicado(
                        RecursoDuplicadoException ex,
                        HttpServletRequest request) {

                return construirRespuesta(
                                HttpStatus.CONFLICT,
                                ex.getMessage(),
                                request);
        }

    @ExceptionHandler(ReglaNegocioException.class)
        public ResponseEntity<ApiErrorResponse> manejarReglaNegocio(
                        ReglaNegocioException ex,
                        HttpServletRequest request) {

                return construirRespuesta(
                                HttpStatus.UNPROCESSABLE_CONTENT,
                                ex.getMessage(),
                                request);
        }

    @ExceptionHandler(SolicitudInvalidaException.class)
        public ResponseEntity<ApiErrorResponse> manejarSolicitudInvalida(
                        SolicitudInvalidaException ex,
                        HttpServletRequest request) {

                return construirRespuesta(
                                HttpStatus.BAD_REQUEST,
                                ex.getMessage(),
                                request);
        }

    private ResponseEntity<ApiErrorResponse> construirRespuesta(
                        HttpStatus status,
                        String mensaje,
                        HttpServletRequest request) {

                ApiErrorResponse error = ApiErrorResponse.builder()
                                .timestamp(LocalDateTime.now())
                                .status(status.value())
                                .error(status.getReasonPhrase())
                                .message(mensaje)
                                .path(request.getRequestURI())
                                .build();

                return ResponseEntity
                                .status(status)
                                .body(error);
        }

    @ExceptionHandler(ValidacionMultipleException.class)
        public ResponseEntity<ApiErrorResponse> manejarValidacionMultiple(
                        ValidacionMultipleException ex,
                        HttpServletRequest request) {

                return construirRespuesta(
                                HttpStatus.UNPROCESSABLE_CONTENT,
                                ex.getMessage(),
                                request,
                                ex.getErrores());
        }

    private ResponseEntity<ApiErrorResponse> construirRespuesta(
                        HttpStatus status,
                        String mensaje,
                        HttpServletRequest request,
                        Map<String, String> errores) {

                ApiErrorResponse error = ApiErrorResponse.builder()
                                .timestamp(LocalDateTime.now())
                                .status(status.value())
                                .error(status.getReasonPhrase())
                                .message(mensaje)
                                .path(request.getRequestURI())
                                .errores(errores)
                                .build();

                return ResponseEntity
                                .status(status)
                                .body(error);
        }
}
