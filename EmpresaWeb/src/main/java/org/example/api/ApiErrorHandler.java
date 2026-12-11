package org.example.api;

import org.example.api.dto.ApiError;
import org.example.service.NegocioException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLException;

/**
 * Usamos esta clase para convertir las excepciones de la API en respuestas JSON con su código HTTP.
 * Solo afecta a los controladores del paquete org.example.api.
 */
@RestControllerAdvice(basePackages = "org.example.api")
public class ApiErrorHandler {

    /**
     * Un error de negocio de tipo "info" (no existe, sin nómina) es un 404.
     * Cualquier otro (datos no válidos) es un 400.
     *
     * @param e excepción lanzada por el servicio
     * @return devuelve el error en JSON con el código que corresponda
     */
    @ExceptionHandler(NegocioException.class)
    public ResponseEntity<ApiError> negocio(NegocioException e) {
        HttpStatus estado = switch (e.getTipo()) {
            case "info" -> HttpStatus.NOT_FOUND;
            case "conflicto" -> HttpStatus.CONFLICT;
            default -> HttpStatus.BAD_REQUEST;
        };
        return ResponseEntity.status(estado)
                .body(new ApiError(estado.value(), e.getTitulo(), e.getMessage()));
    }

    /**
     * Un fallo de base de datos es un 500. El detalle solo se escribe en el log,
     * al cliente no se le enseña.
     *
     * @param e excepción lanzada por el DAO
     * @return devuelve un error genérico en JSON
     */
    @ExceptionHandler(SQLException.class)
    public ResponseEntity<ApiError> sql(SQLException e) {
        e.printStackTrace();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiError(500, "Error interno", "Ha fallado la consulta a la base de datos."));
    }
}