package org.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Usamos esta clase para mostrar la página de login.
 * La comprobación del usuario y la contraseña no la hacemos nosotros: la hace Spring Security
 * al recibir el formulario en /login.
 */
@Controller
public class LoginController {

    /**
     * Muestra el formulario de inicio de sesión
     *
     * @return devuelve el nombre de la plantilla login
     */
    @GetMapping("/login")
    public String login() {
        return "login";
    }
}