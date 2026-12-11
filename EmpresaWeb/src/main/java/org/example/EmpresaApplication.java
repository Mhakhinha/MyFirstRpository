package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Usamos esta clase para arrancar la aplicación. Como tenemos SpringBoot
 * ya no nos hace falta desplegar un war en un Tomcat como lo haciamos antes.
 */

@SpringBootApplication
public class EmpresaApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmpresaApplication.class,args);
    }

}
