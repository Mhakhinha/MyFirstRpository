package org.example.controller;

import javax.servlet.http.HttpServletRequest;

/**
 * Usamos esta clase para preparar los mensajes de información o de error.
 * Ya no hace el forward (eso lo hace el FrontController): solo deja los datos
 * en la petición y devuelve el nombre de la vista de mensajes.
 */
public final class Mensajes {

    public static final String VISTA = "mensaje";

    private Mensajes() {
    }

    /**
     * Prepara el mensaje en la petición.
     *
     * @param request petición actual
     * @param tipo    "info" o "error"
     * @param titulo  título del mensaje
     * @param texto   texto explicativo
     * @return el nombre de la vista que muestra el mensaje
     */
    public static String mostrar(HttpServletRequest request, String tipo, String titulo, String texto) {
        request.setAttribute("tipo", tipo);
        request.setAttribute("titulo", titulo);
        request.setAttribute("texto", texto);
        return VISTA;
    }
}
