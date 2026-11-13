package org.example.command;

import org.example.model.Empleado;
import org.example.service.EmpleadoService;
import org.example.service.NegocioException;

import javax.servlet.http.HttpServletRequest;
import java.sql.SQLException;

/** accion=editar: muestra el formulario de edición con los datos actuales del empleado. */
public class EditarCommand implements Comando {

    private final EmpleadoService servicio;

    public EditarCommand(EmpleadoService servicio) {
        this.servicio = servicio;
    }

    @Override
    public String ejecutar(HttpServletRequest request) throws NegocioException, SQLException {
        String dni = request.getParameter("dni");
        Empleado empleado = servicio.obtenerEmpleado(dni);

        request.setAttribute("empleado", empleado);
        request.setAttribute("nomina", servicio.obtenerNomina(dni));
        return "editarEmpleado";
    }
}
