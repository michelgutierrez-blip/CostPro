package com.sena.costpro.exceptions;

import java.util.Map;

import lombok.Getter;

public class CustomExceptions {

    private CustomExceptions() {
    }

    // Excepción para reglas de negocio
    public static class ReglaNegocioException
            extends RuntimeException {

        public ReglaNegocioException(String mensaje) {
            super(mensaje);
        }
    }

    // Excepción para solicitudes inválidas
    public static class SolicitudInvalidaException
            extends RuntimeException {

        public SolicitudInvalidaException(String mensaje) {
            super(mensaje);
        }
    }

    // Excepción para múltiples errores de validación
    @Getter
    public static class ValidacionMultipleException
            extends RuntimeException {

        private final Map<String, String> errores;

        public ValidacionMultipleException(
                Map<String, String> errores) {

            super("Se encontraron errores en los datos proporcionados");

            this.errores = Map.copyOf(errores);
        }
    }

}
