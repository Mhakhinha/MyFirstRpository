package org.example.command;

import javax.servlet.http.HttpServletRequest;

/**
 * Comando para las acciones que solo muestran una página sin consultar nada (los formularios de búsqueda).
 */
public class VistaCommand implements Comando {

    private final String vista;

    public VistaCommand(String vista) {
        this.vista = vista;
    }

    @Override
    public String ejecutar(HttpServletRequest request) {
        return vista;
    }
}
