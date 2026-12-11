package org.example.api.dto;

/**
 * Usamos este registro para devolver en JSON el sueldo de un empleado
 *
 * @param dni    DNI del empleado
 * @param nombre nombre del empleado
 * @param sueldo sueldo calculado
 */
public record SalarioDTO(String dni, String nombre, double sueldo) {
}