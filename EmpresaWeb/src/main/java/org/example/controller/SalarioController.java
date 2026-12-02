package org.example.controller;

import org.example.model.Empleado;
import org.example.model.Nomina;
import org.example.service.EmpleadoService;
import org.example.service.NegocioException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.sql.SQLException;

/**
 * Usamos esta clase para gestionar las peticiones de /salario
 * ya sea para mostrar el formulario
 * como para consultar el empleado y su nómina a partir de un DNI
 */
@Controller
@RequestMapping("/salario")
public class SalarioController {

    private final EmpleadoService servicio;

    /**
     * Spring nos entrega el servicio ya creado IoC
     *
     * @param servicio servicio con la lógica de empleados y nóminas
     */
    public SalarioController(EmpleadoService servicio) {
        this.servicio = servicio;
    }

    /**
     * Muestra el formulario para pedir el DNI
     *
     * @return devuelve el nombre de la vista "buscarSalario"
     */
    @GetMapping
    public String formulario() {
        return "buscarSalario";
    }

    /**
     * Consulta el empleado y su nómina y los muestra en salario.jsp
     *
     * @param dni
     * @param model datos que verá la vista
     * @return
     * @throws NegocioException
     * @throws SQLException
     */
    @GetMapping("/consulta")
    public String consultar(@RequestParam(name = "dni", required = false) String dni,
                            Model model) throws NegocioException, SQLException {

        Empleado empleado = servicio.obtenerEmpleado(dni);
        Nomina nomina = servicio.obtenerNomina(dni);

        if (nomina == null) {
            throw new NegocioException("info", "Sin nómina",
                    "El empleado " + empleado.getNombre() + " no tiene nómina registrada.");
        }
        model.addAttribute("empleado", empleado);
        model.addAttribute("nomina", nomina);
        return "salario";
    }
}