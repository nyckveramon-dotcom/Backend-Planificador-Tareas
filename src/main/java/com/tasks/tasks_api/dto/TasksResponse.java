package com.tasks.tasks_api.dto;
import com.tasks.tasks_api.model.Tasks;

import java.time.LocalDate;
import java.time.LocalTime;

public record TasksResponse(
        Long id,
        String nombre,
        String descripcion,
        LocalTime horaInicio,
        LocalTime horaFin,
        LocalDate fechaEntrega,
        String categoria,
        String prioridad,
        String estado
) {
    public static TasksResponse desde(Tasks tasks){
        return new TasksResponse(
                tasks.getId(),
                tasks.getNombre(),
                tasks.getDescripcion(),
                tasks.getHoraInicio(),
                tasks.getHoraFin(),
                tasks.getFechaEntrega(),
                tasks.getCategoria(),
                tasks.getPrioridad(),
                tasks.getEstado()
        );
    }
}
