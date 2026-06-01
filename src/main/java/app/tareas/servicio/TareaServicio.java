package app.tareas.servicio;

import app.tareas.modelo.Tarea;
import app.tareas.repositorio.TareaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TareaServicio implements ITareaServicio {

    @Autowired // Inyección automática de dependencias
    private TareaRepositorio tareaRepositorio;

    @Override
    public List<Tarea> listarTareas() {
        List<Tarea> tareas = tareaRepositorio.findAll();

        return tareas;
    }

    @Override
    public Tarea buscarTareaPorId(Integer id) {
        Tarea tarea = tareaRepositorio.findById(id).orElse(null);

        return tarea;
    }

    @Override
    public void guardarTarea(Tarea tarea) {
        tareaRepositorio.save(tarea);
    }

    @Override
    public void eliminarTarea(Integer id) {
        tareaRepositorio.deleteById(id);
    }
}
