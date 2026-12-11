package org.example.api.dto;

/**
 * Usamos este registro para devolver los errores de la API con el mismo formato siempre
 *
 * @param status  codigo del error HTTP
 * @param error   un brebe Titulo de el error
 * @param mensaje una brebe explicación para quien usa la API
 */
public record ApiError(int status, String error, String mensaje) {
}