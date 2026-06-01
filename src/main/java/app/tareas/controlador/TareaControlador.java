package app.tareas.controlador;

import app.tareas.modelo.Tarea;
import app.tareas.servicio.TareaServicio;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class TareaControlador {

    private static final Logger log = LoggerFactory.getLogger(TareaControlador.class);

    @Autowired
    private TareaServicio tareaServicio;

    @GetMapping("/")
    public String inicio(ModelMap modelo) { // 'ModelMap' = 'Map<String, Object>' este objeto permite pasar datos del controlador a la vista
        List<Tarea> tareas = tareaServicio.listarTareas();
        modelo.put("tareas", tareas);
        tareas.forEach((tarea) -> log.info(tarea.toString()));

        return "index";
    }

    @GetMapping("/crear")
    public String formularioCrear() {
        return "crear";
    }

    @PostMapping("/crear")
    public String guardar(Tarea tarea) {
        try {
            log.info("Tarea a guardar: " + tarea.toString());
            tareaServicio.guardarTarea(tarea);

        } catch (Exception e) {
            log.error("Error al guardar la tarea: " + e.getMessage());
        }

        return "redirect:/";
    }

    @GetMapping("/editar/{id}")
    public String formularioEditar(@PathVariable Integer id, ModelMap modelo) {
        Tarea tarea = tareaServicio.buscarTareaPorId(id);
        modelo.put("tarea", tarea);

        return "editar";
    }

    @PostMapping("/editar")
    public String editar(Tarea tarea) {
        try {
            log.info("Tarea a editar: " + tarea.toString());
            Tarea tareaExistente = tareaServicio.buscarTareaPorId(tarea.getId());

            tareaExistente.setTitulo(tarea.getTitulo());
            tareaExistente.setDescripcion(tarea.getDescripcion());
            tareaExistente.setEstado(tarea.getEstado());

            tareaServicio.guardarTarea(tareaExistente);

        } catch (Exception e) {
            log.error("Error al editar la tarea: " + e.getMessage());
        }

        return "redirect:/";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        try {
            log.info("Tarea a eliminar ID: " + id);
            tareaServicio.eliminarTarea(id);

        } catch (Exception e) {
            log.error("Error al eliminar la tarea: " + e.getMessage());
        }

        return "redirect:/";
    }
}
