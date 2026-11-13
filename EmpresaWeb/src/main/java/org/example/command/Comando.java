package org.example.command;

import org.example.service.NegocioException;

import javax.servlet.http.HttpServletRequest;
import java.sql.SQLException;

/**
 * PATRÓN COMMAND: cada acción de la aplicación es un objeto con un único método.
 * Recibe la petición, llama al servicio, deja los datos en la petición (el modelo para la vista)
 * y devuelve el nombre de la vista a mostrar.
 */
@FunctionalInterface
public interface Comando {

    /**
     * @param request petición actual
     * @return nombre de la vista (sin ruta ni extensión), por ejemplo "listado"
     * @throws NegocioException si hay un error previsto (datos no válidos, no encontrado...)
     * @throws SQLException     si falla la base de datos
     */
    String ejecutar(HttpServletRequest request) throws NegocioException, SQLException;
}
