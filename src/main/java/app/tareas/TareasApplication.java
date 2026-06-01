package app.tareas;

import app.tareas.modelo.Estado;
import app.tareas.modelo.Tarea;
import app.tareas.servicio.ITareaServicio;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
// import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Scanner;

// @SpringBootApplication // IMPORTANTE, se comenta para que no se ejecute la aplicación de consola
public class TareasApplication implements CommandLineRunner {

    @Autowired
    private ITareaServicio tareaServicio;

    private static final Logger log = LoggerFactory.getLogger(TareasApplication.class);

	public static void main(String[] args) {
        log.info("Iniciando aplicación");
		SpringApplication.run(TareasApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        tareasApp();
    }

    private void tareasApp() {
        log.info("*** Aplicación de tareas ***");

        boolean salir = false;
        Scanner consola = new Scanner(System.in);

        while (!salir) {
            int opcion = mostrarMenu(consola);
            salir = ejecutarOpciones(consola, opcion);
        }
    }

    private int mostrarMenu(Scanner consola) {
        log.info("*** Menu ***");
        log.info("1. listar tareas");
        log.info("2. buscar tareas");
        log.info("3. agregar tarea");
        log.info("4. modificar tarea");
        log.info("5. eliminar tarea");
        log.info("6. salir");
        log.info("Elige una opción");

        return Integer.parseInt(consola.nextLine());
    }

    private boolean ejecutarOpciones(Scanner consola, int opcion) {
        boolean salir = false;

        switch (opcion) {
            case 1:
                log.info("--- Listar tareas ---");

                List<Tarea> tareas = tareaServicio.listarTareas();
                tareas.forEach(tarea -> log.info(tarea.toString()));
                break;
            case 2:
                log.info("--- Buscar tarea por Id ---");

                log.info("ID: ");
                int tareaId = Integer.parseInt(consola.nextLine());

                Tarea tarea = tareaServicio.buscarTareaPorId(tareaId);

                if (tarea != null) {
                    log.info(tarea.toString());
                } else {
                    log.info("Tarea no encontrada");
                }
                break;
            case 3:
                log.info("--- Agregar tarea ---");

                log.info("Título:");
                String titulo = consola.nextLine();

                log.info("Descripción:");
                String descripcion = consola.nextLine();

                log.info("Estado (1.Pendiente, 2.En curso, 3.Finalizado):");
                int estadoId = Integer.parseInt(consola.nextLine());

                Estado estado = Estado.builder()
                        .id(estadoId)
                        .build();

                Tarea nuevaTarea = Tarea.builder()
                        .titulo(titulo)
                        .descripcion(descripcion)
                        .estado(estado)
                        .build();

                tareaServicio.guardarTarea(nuevaTarea);
                log.info("--- Tarea guardada ---");
                break;
            case 4:
                log.info("--- Modificar tarea ---");

                log.info("ID: ");
                int tareaIdModificar = Integer.parseInt(consola.nextLine());

                Tarea buscarTarea = tareaServicio.buscarTareaPorId(tareaIdModificar);
                if (buscarTarea != null) {
                    log.info("Nuevo título:");
                    String nuevoTitulo = consola.nextLine();

                    log.info("Nueva descripción:");
                    String nuevaDescripcion = consola.nextLine();

                    log.info("Nuevo estado (1.Pendiente, 2.En curso, 3.Finalizado):");
                    int nuevoEstadoId = Integer.parseInt(consola.nextLine());

                    Estado nuevoEstado = Estado.builder()
                            .id(nuevoEstadoId)
                            .build();

                    Tarea tareaModificar = Tarea.builder()
                            .id(tareaIdModificar)
                            .titulo(nuevoTitulo)
                            .descripcion(nuevaDescripcion)
                            .estado(nuevoEstado)
                            .build();

                    tareaServicio.guardarTarea(tareaModificar);
                    log.info("--- Tarea modificada ---");
                } else {
                    log.info("Tarea a modificar no encontrada");
                }
                break;
            case 5:
                log.info("--- Eliminar tarea ---");

                log.info("ID: ");
                int tareaIdEliminar = Integer.parseInt(consola.nextLine());

                Tarea eliminarTarea = tareaServicio.buscarTareaPorId(tareaIdEliminar);
                if (eliminarTarea != null) {
                    tareaServicio.eliminarTarea(eliminarTarea.getId());
                    log.info("--- Tarea eliminada ---");
                } else {
                    log.info("Tarea a eliminar no encontrada");
                }
                break;
            case 6:
                log.info("--- Salir ---");
                salir = true;
                break;
            default:
                log.info("--- Opción invalida ---");
                break;
        }
        return salir;
    }
}
