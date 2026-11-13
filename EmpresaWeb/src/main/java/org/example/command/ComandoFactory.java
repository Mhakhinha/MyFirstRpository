package org.example.command;

import org.example.controller.Mensajes;
import org.example.service.EmpleadoService;

import java.util.HashMap;
import java.util.Map;

/**
 * PATRÓN FACTORY: dado el texto de "accion" devuelve el Comando que lo gestiona.
 * Así el FrontController no necesita un if/switch gigante ni conocer ninguna clase concreta;
 * para añadir una acción nueva solo se crea el comando y se registra aquí.
 * Los comandos no guardan datos de la petición, por lo que se pueden compartir entre hilos.
 */
public final class ComandoFactory {

    private static final Map<String, Comando> COMANDOS = new HashMap<>();

    static {
        EmpleadoService servicio = new EmpleadoService();

        COMANDOS.put("listar", new ListarCommand(servicio));
        COMANDOS.put("formBuscar", new VistaCommand("buscarEmpleado"));
        COMANDOS.put("buscar", new BuscarCommand(servicio));
        COMANDOS.put("formSalario", new VistaCommand("buscarSalario"));
        COMANDOS.put("salario", new SalarioCommand(servicio));
        COMANDOS.put("editar", new EditarCommand(servicio));
        COMANDOS.put("guardar", new GuardarCommand(servicio));
    }

    private ComandoFactory() {
    }

    /**
     * @param accion valor del parámetro "accion"
     * @return el comando asociado; si no existe, un comando que muestra un error
     */
    public static Comando obtener(String accion) {
        Comando comando = COMANDOS.get(accion);
        if (comando != null) {
            return comando;
        }
        return request -> Mensajes.mostrar(request, "error", "Acción no válida",
                "La acción solicitada no existe.");
    }
}
