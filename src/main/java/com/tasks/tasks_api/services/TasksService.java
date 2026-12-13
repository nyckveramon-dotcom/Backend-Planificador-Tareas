package com.tasks.tasks_api.services;
import com.tasks.tasks_api.dto.TasksRequest;
import com.tasks.tasks_api.dto.TasksResponse;
import com.tasks.tasks_api.model.Tasks;
import com.tasks.tasks_api.repository.TasksRepository;
import com.tasks.tasks_api.exception.RecursoNoEncontradoException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TasksService {
    private final TasksRepository tasksRepository;

    public TasksService(TasksRepository tasksRepository){
        this.tasksRepository = tasksRepository;
    }

    public List<TasksResponse> listar(){
        return tasksRepository.findAll()
                .stream()
                .map(TasksResponse::desde)
                .toList();
    }

    public TasksResponse buscarPorId(Long id) {
        Optional<Tasks> encontrado = tasksRepository.findById(id);
        if (encontrado.isEmpty()){
            throw new RecursoNoEncontradoException("Tarea no encontrada con id: " + id);
        }
        return TasksResponse.desde(encontrado.get());
    }

    public TasksResponse crear(TasksRequest datos){
        Tasks nuevo = datos.aEntidad();
        nuevo.setId(null);
        if (nuevo.getEstado() == null || nuevo.getEstado().isBlank()) {
            nuevo.setEstado("PORHACER");
        }
        Tasks guardado = tasksRepository.save(nuevo);
        return TasksResponse.desde(guardado);
    }

    public TasksResponse actualizar(Long id, TasksRequest datos){
        Optional<Tasks> encontrado = tasksRepository.findById(id);
        if(encontrado.isEmpty()){
            throw new RecursoNoEncontradoException("Tarea no encontrada con id: " + id);
        }

        Tasks tasks = encontrado.get();
        tasks.setNombre(datos.nombre());
        tasks.setDescripcion(datos.descripcion());
        tasks.setHoraInicio(datos.horaInicio());
        tasks.setHoraFin(datos.horaFin());
        tasks.setFechaEntrega(datos.fechaEntrega());
        tasks.setCategoria(datos.categoria());
        tasks.setPrioridad(datos.prioridad());

        Tasks actualizado = tasksRepository.save(tasks);
        return TasksResponse.desde(actualizado);
    }

    public void eliminar(Long id){
        if(!tasksRepository.existsById(id)){
            throw new RecursoNoEncontradoException("Tarea no encontrada con id: " + id);
        }
        tasksRepository.deleteById(id);
    }

}
