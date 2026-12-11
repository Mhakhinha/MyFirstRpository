package org.example.api;

import org.example.api.dto.EmpleadoCrearRequest;
import org.example.api.dto.EmpleadoRequest;
import org.example.api.dto.SalarioDTO;
import org.example.model.Empleado;
import org.example.model.Nomina;
import org.example.service.EmpleadoService;
import org.example.service.NegocioException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.sql.SQLException;
import java.util.List;

/**
 * Usamos esta clase para dar los servicios REST de empleados y nominas
 * Lo que devuelve se pasa automaticamente a JSON.
 * Esta clase no es que haga mucha logica ya que la hace EmpleadoService
 */
@RestController
@RequestMapping("/api/empleados")
public class EmpleadoRestController {

    private final EmpleadoService servicio;

    /**
     * Spring nos entrega el servicio ya creado (inyección de dependencias)
     *
     * @param servicio servicio con la lógica de negocio
     */
    public EmpleadoRestController(EmpleadoService servicio) {
        this.servicio = servicio;
    }

    /**
     * GET /api/empleados : lista los empleados, con filtros opcionales (?sexo=F&categoria=2)
     *
     * @return devuelve la lista de empleados en JSON
     * @throws NegocioException si la categoría o los años no son números
     * @throws SQLException     nos saldrá si en algún momento falla la consulta SQL
     */
    @GetMapping
    public List<Empleado> listar(@RequestParam(name = "nombre", required = false) String nombre,
                                 @RequestParam(name = "dni", required = false) String dni,
                                 @RequestParam(name = "sexo", required = false) String sexo,
                                 @RequestParam(name = "categoria", required = false) String categoria,
                                 @RequestParam(name = "anyos", required = false) String anyos)
            throws NegocioException, SQLException {
        return servicio.buscar(vacio(nombre), vacio(dni), vacio(sexo), vacio(categoria), vacio(anyos));
    }

    /**
     * GET /api/empleados/{dni} : devuelve un empleado
     *
     * @param dni DNI que viaja en la URL
     * @return devuelve el empleado en JSON
     * @throws NegocioException si no existe (se convierte en 404)
     * @throws SQLException     nos saldrá si en algún momento falla la consulta SQL
     */
    @GetMapping("/{dni}")
    public Empleado obtener(@PathVariable String dni) throws NegocioException, SQLException {
        return servicio.obtenerEmpleado(dni);
    }

    /**
     * GET /api/empleados/{dni}/salario : devuelve el sueldo de un empleado
     *
     * @param dni DNI que viaja en la URL
     * @return devuelve dni, nombre y sueldo en JSON
     * @throws NegocioException si no existe el empleado o no tiene nómina (se convierte en 404)
     * @throws SQLException     nos saldrá si en algún momento falla la consulta SQL
     */
    @GetMapping("/{dni}/salario")
    public SalarioDTO salario(@PathVariable String dni) throws NegocioException, SQLException {
        Empleado empleado = servicio.obtenerEmpleado(dni);
        Nomina nomina = servicio.obtenerNominaDe(empleado);
        return new SalarioDTO(empleado.getDni(), empleado.getNombre(), nomina.getSueldo());
    }

    /**
     * POST /api/empleados : crea un empleado nuevo
     *
     * @param request datos del empleado en el cuerpo (JSON)
     * @return devuelve 201 Created con el sueldo y la dirección del nuevo recurso en la cabecera Location
     * @throws NegocioException si los datos no son válidos (400) o el DNI ya existe (409)
     * @throws SQLException     nos saldrá si en algún momento falla la consulta SQL
     */
    @PostMapping
    public ResponseEntity<SalarioDTO> crear(@RequestBody EmpleadoCrearRequest request)
            throws NegocioException, SQLException {
        double sueldo = servicio.crear(request.dni(), request.nombre(), request.sexo(),
                request.categoria(), request.anyos());
        String dni = request.dni().trim().toUpperCase();
        URI ubicacion = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{dni}").buildAndExpand(dni).toUri();
        return ResponseEntity.created(ubicacion)
                .body(new SalarioDTO(dni, request.nombre().trim(), sueldo));
    }

    /**
     * PUT /api/empleados/{dni} : modifica un empleado y recalcula su sueldo
     *
     * @param dni     DNI que viaja en la URL
     * @param request datos nuevos en el cuerpo (JSON)
     * @return devuelve dni, nombre y el sueldo nuevo
     * @throws NegocioException si los datos no son válidos (400) o no existe (404)
     * @throws SQLException     nos saldrá si en algún momento falla la consulta SQL
     */
    @PutMapping("/{dni}")
    public SalarioDTO modificar(@PathVariable String dni, @RequestBody EmpleadoRequest request)
            throws NegocioException, SQLException {
        double sueldo = servicio.modificar(dni, request.nombre(), request.sexo(),
                request.categoria(), request.anyos());
        return new SalarioDTO(dni.trim().toUpperCase(), request.nombre().trim(), sueldo);
    }

    /**
     * DELETE /api/empleados/{dni} : elimina un empleado y su nómina
     *
     * @param dni DNI que viaja en la URL
     * @return devuelve 204 No Content, sin cuerpo
     * @throws NegocioException si no existe (404)
     * @throws SQLException     nos saldrá si en algún momento falla la consulta SQL
     */
    @DeleteMapping("/{dni}")
    public ResponseEntity<Void> eliminar(@PathVariable String dni) throws NegocioException, SQLException {
        servicio.eliminar(dni);
        return ResponseEntity.noContent().build();
    }

    /** Convierte un parámetro que no llegó (null) en cadena vacía, que el DAO ignora */
    private String vacio(String valor) {
        return valor == null ? "" : valor;
    }
}