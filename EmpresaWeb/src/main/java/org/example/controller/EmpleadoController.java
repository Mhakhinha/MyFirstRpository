package org.example.controller;

import org.example.model.Empleado;
import org.example.service.EmpleadoService;
import org.example.service.NegocioException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.sql.SQLException;
import java.util.List;
import java.util.Locale;

/**
 * Usamos esta clase para gestionar las peticiones de /empleados
 * ya sea listar, buscar, mostrar el formulario de edición
 * y guardar los cambios.
 */

@Controller
@RequestMapping("/empleados")
public class EmpleadoController {

    private final EmpleadoService service;

    /**
     * Spring nos da el servicio ya creado con la IoC
     *
     * @param service
     */

    public EmpleadoController(EmpleadoService service) {
        this.service = service;
    }

    /**
     * Consulta todos los empleados y los muestra en listado.jsp
     *
     * @param model
     * @return devuelve el nombre de la vista "listado"
     * @throws NegocioException
     * @throws SQLException
     */

    @GetMapping
    public String listar(Model model) throws NegocioException, SQLException{
        List<Empleado> empleados = service.listar();
        if(empleados.isEmpty()){
            throw new NegocioException("info" , "Sin resultados", "Todavia no hay ningun empleado en nuestra base de datos");
        }
        model.addAttribute("empleados", empleados);
        return "listado";
    }

    /**
     * Muestra el formulario de busqueda
     *
     * @return
     */

    @GetMapping("/buscar")
    public String formularioBuscar(){
        return "buscarEmpleado";
    }

    /**
     * Busca empleados por cualquiera de sus datos y los muestra en resultados.jsp
     * Los parametros que le llegan vacio los ignora
     *
     * @param nombre
     * @param dni
     * @param sexo
     * @param categoria
     * @param anyos
     * @param model los datos que verá la vista
     * @return
     * @throws NegocioException
     * @throws SQLException
     */

    @GetMapping("/resultados")
    public String buscar(@RequestParam(name = "nombre", required = false) String nombre,
                         @RequestParam(name = "dni", required = false) String dni,
                         @RequestParam(name = "sexo", required = false) String sexo,
                         @RequestParam(name = "categoria", required = false) String categoria,
                         @RequestParam(name = "anyos", required = false) String anyos,
                         Model model) throws NegocioException, SQLException {

        List<Empleado> empleados = service.buscar(nombre, dni, sexo, categoria, anyos);
        if (empleados.isEmpty()) {
            throw new NegocioException("info", "Sin resultados",
                    "Ningún empleado cumple los criterios de búsqueda.");
        }
        model.addAttribute("empleados", empleados);
        return "resultados";
    }

    /**
     * Muestra el formulario de edicion con los datos actuales del empleado
     *
     * @param dni
     * @param model
     * @return
     * @throws NegocioException
     * @throws SQLException
     */

    @GetMapping("/editar")
    public String editar(@RequestParam(name = "dni", required = false) String dni,
                         Model model) throws NegocioException, SQLException {

        model.addAttribute("empleado", service.obtenerEmpleado(dni));
        model.addAttribute("nomina", service.obtenerNomina(dni));
        return "editarEmpleado";
    }

    /**
     *Guarda los cambios del formulario de edicion
     * el sueldo no se edita ya que se recalcula en el servicio
     *
     * @param dni
     * @param nombre
     * @param sexo
     * @param categoria
     * @param anyos
     * @return
     * @throws NegocioException
     * @throws SQLException
     */

    @PostMapping("/guardar")
    public ModelAndView guardar(@RequestParam(name = "dni", required = false) String dni,
                                @RequestParam(name = "nombre", required = false) String nombre,
                                @RequestParam(name = "sexo", required = false) String sexo,
                                @RequestParam(name = "categoria", required = false) String categoria,
                                @RequestParam(name = "anyos", required = false) String anyos)
            throws NegocioException, SQLException {

        double sueldo = service.modificar(dni, nombre, sexo, categoria, anyos);

        return Mensajes.mostrar("info", "Empleado modificado",
                "Se han guardado los datos de " + nombre.trim() + ". Su nuevo sueldo es "
                        + String.format(Locale.forLanguageTag("es-ES"), "%.2f", sueldo) + " €.");
    }





}
