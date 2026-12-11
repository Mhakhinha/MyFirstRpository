package org.example.api.dto;

/**
 * Usamos este registro para recibir en JSON los datos de un empleado nuevo
 *
 * @param dni       DNI del empleado
 * @param nombre    el nombre
 * @param sexo      "M" o "F"
 * @param categoria la categoría (de 1 a 6)
 * @param anyos     los años trabajados
 */
public record EmpleadoCrearRequest(String dni, String nombre, String sexo, int categoria, int anyos) {
}