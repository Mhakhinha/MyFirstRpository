package org.example.controller;

import org.example.service.NegocioException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Usamos esta clase para capturar en un solo sitio los errores de todos los controladores
 * y mostrarlos en la página de mensajes (antes lo hacía el try/catch del FrontController)
 */
@ControllerAdvice

public class GestorErrores {

    private static final Logger LOGGER = Logger.getLogger(GestorErrores.class.getName());

    /**
     * Los errores que tienen que ver con lo que es la logica de negocio.
     *
     * @param e nuestra excepcion
     * @return devuelve la vista del mensaje con el tipo y el titulo de la excepcion.
     */

    @ExceptionHandler(NegocioException.class)
    public ModelAndView negocio(NegocioException e){
        return Mensajes.mostrar(e.getTipo(),e.getTitulo(),e.getMessage());
    }

    /**
     * Los errores que tienen que ver con la base de datos
     * el log guarda el detalle del error
     * y al usuario se le da basicamente un mensaje de disculpa
     * explicandole que ha hanido un problema en la base de datos.
     *
     * @param e nuestra excepcion
     * @return devuelve la vista con un mensaje disculpandonos por el error de la base de datos.
     */

    @ExceptionHandler(SQLException.class)
    public ModelAndView baseDeDatos(SQLException e ){
        LOGGER.log(Level.SEVERE, "Error relacionado con la base de datos", e);
        return Mensajes.mostrar("error", "Error relacionado con la base de datos",
                "No se pudo completar la operción. Intentalo de nuevo más tarde, estamos intentando arreglar el error. Disculpe las molestias");
    }

}
