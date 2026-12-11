package org.example.api.dto;

/**
 * Usamos este registro para recibir en un JSON los datos que podemos modificar de un empleado
 * El DNI no esta porque lo pusimos anteriormente en la URL y el sueldo tampoco porque se calcula solo
 *
 * @param nombre    nuevo nombre
 * @param sexo      "M" o "F"
 * @param categoria categoría nueva (puede ser de 1 a 6)
 * @param anyos     años trabajados
 */
public record EmpleadoRequest(String nombre, String sexo, int categoria, int anyos) {
}