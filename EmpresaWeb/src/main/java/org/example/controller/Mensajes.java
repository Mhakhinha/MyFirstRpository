package org.example.controller;

import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;

/**
 * Usamos esta clase para mostrar mensajes de información o de error
 */
public final class Mensajes {

    private Mensajes() {
    }

    /**
     * Creamos la vista de la clase "Mensajes" con sus datos.
     *
     * @param tipo
     * @param titulo
     * @param texto
     * @return
     */

    public static ModelAndView mostrar(String tipo, String titulo, String texto){
        ModelAndView mv = new ModelAndView("mensaje");
        mv.addObject("tipo", tipo);
        mv.addObject("titulo", titulo);
        mv.addObject("texto", texto);
        return mv;
    }
}