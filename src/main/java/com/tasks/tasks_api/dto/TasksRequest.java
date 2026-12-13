package com.tasks.tasks_api.dto;
import com.tasks.tasks_api.model.Tasks;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalTime;

public record TasksRequest(
        @NotBlank(message = "El nombre de la tarea es obligatorio")
        String nombre,

        @NotBlank(message = "La descripción es obligatoria")
        String descripcion,

        @NotNull(message = "La hora de inicio es obligatoria")
        LocalTime horaInicio,

        @NotNull(message = "La hora final es obligatoria")
        LocalTime horaFin,

        @NotNull(message = "La fecha de entrega es obligatoria")
        LocalDate fechaEntrega,

        @NotBlank(message = "La categoria es obligatoria")
        String categoria,

        @NotBlank(message = "La priorida es obligatoria")
        String prioridad
) {
    public Tasks aEntidad(){
        Tasks tasks = new Tasks();
        tasks.setNombre(nombre);
        tasks.setDescripcion(descripcion);
        tasks.setHoraInicio(horaInicio);
        tasks.setHoraFin(horaFin);
        tasks.setFechaEntrega(fechaEntrega);
        tasks.setCategoria(categoria);
        tasks.setPrioridad(prioridad);
        tasks.setEstado("PORHACER");
        return tasks;
    }
}
