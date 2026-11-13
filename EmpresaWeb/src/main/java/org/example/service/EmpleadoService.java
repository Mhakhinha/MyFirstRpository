package org.example.service;

import org.example.dao.EmpleadoDAO;
import org.example.dao.NominaDAO;
import org.example.model.Empleado;
import org.example.model.Nomina;

import java.sql.SQLException;
import java.util.List;

/**
 * PATRÓN SERVICE LAYER (hace también de fachada): reúne la lógica de negocio que antes
 * estaba repartida en los servlets (validaciones, normalizar el DNI, recalcular la nómina)
 * y oculta a los comandos que existen dos DAOs distintos.
 * No sabe nada de HttpServletRequest, así que se podría probar sin servidor.
 */
public class EmpleadoService {

    private final EmpleadoDAO empleadoDAO = new EmpleadoDAO();
    private final NominaDAO nominaDAO = new NominaDAO();

    public List<Empleado> listar() throws SQLException {
        return empleadoDAO.listar();
    }

    public List<Empleado> buscar(String nombre, String dni, String sexo,
                                 String categoria, String anyos) throws NegocioException, SQLException {
        try {
            return empleadoDAO.buscar(nombre, dni, sexo, categoria, anyos);
        } catch (NumberFormatException e) {
            throw numerosNoValidos();
        }
    }

    /**
     * Devuelve el empleado con ese DNI.
     *
     * @throws NegocioException si el DNI está vacío o no existe el empleado
     */
    public Empleado obtenerEmpleado(String dni) throws NegocioException, SQLException {
        String dniLimpio = normalizarDni(dni);
        Empleado empleado = empleadoDAO.obtener(dniLimpio);
        if (empleado == null) {
            throw new NegocioException("info", "Empleado no encontrado",
                    "No existe ningún empleado con el DNI " + dniLimpio + ".");
        }
        return empleado;
    }

    /**
     * Devuelve la nómina del empleado o null si no tiene.
     */
    public Nomina obtenerNomina(String dni) throws NegocioException, SQLException {
        return nominaDAO.obtener(normalizarDni(dni));
    }

    /**
     * Valida los datos, actualiza el empleado y recalcula (o crea) su nómina.
     *
     * @return el nuevo sueldo
     * @throws NegocioException si los datos no son válidos o el empleado no existe
     */
    public double modificar(String dni, String nombre, String sexo,
                            String categoriaTxt, String anyosTxt) throws NegocioException, SQLException {

        String dniLimpio = normalizarDni(dni);
        if (empleadoDAO.obtener(dniLimpio) == null) {
            throw new NegocioException("info", "Empleado no encontrado",
                    "El empleado que intentas modificar no existe.");
        }
        if (nombre == null || nombre.isBlank() || !("M".equals(sexo) || "F".equals(sexo))) {
            throw new NegocioException("error", "Datos no válidos",
                    "El nombre es obligatorio y el sexo debe ser M o F.");
        }

        int categoria;
        int anyos;
        try {
            categoria = Integer.parseInt(categoriaTxt.trim());
            anyos = Integer.parseInt(anyosTxt.trim());
        } catch (NumberFormatException | NullPointerException e) {
            throw numerosNoValidos();
        }
        if (categoria < 1 || categoria > 6 || anyos < 0) {
            throw new NegocioException("error", "Datos no válidos",
                    "La categoría debe estar entre 1 y 6 y los años no pueden ser negativos.");
        }

        // 1. se actualiza el empleado
        empleadoDAO.actualizar(new Empleado(nombre.trim(), dniLimpio, sexo, categoria, anyos));

        // 2. se recalcula el sueldo y se actualiza (o se crea) la nómina
        double sueldo = Nomina.calcularSueldo(categoria, anyos);
        Nomina nomina = new Nomina(dniLimpio, sueldo);
        if (nominaDAO.obtener(dniLimpio) == null) {
            nominaDAO.insertar(nomina);
        } else {
            nominaDAO.actualizar(nomina);
        }
        return sueldo;
    }

    private String normalizarDni(String dni) throws NegocioException {
        if (dni == null || dni.isBlank()) {
            throw new NegocioException("error", "DNI no válido", "Debes indicar el DNI del empleado.");
        }
        return dni.trim().toUpperCase();
    }

    private NegocioException numerosNoValidos() {
        return new NegocioException("error", "Datos no válidos",
                "La categoría y los años trabajados deben ser números enteros.");
    }
}
