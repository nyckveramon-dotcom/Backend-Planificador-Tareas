package com.tasks.tasks_api.controller;

import com.tasks.tasks_api.dto.TasksRequest;
import com.tasks.tasks_api.dto.TasksResponse;
import com.tasks.tasks_api.services.TasksService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TasksController {

    private final TasksService tasksService;

    public TasksController(TasksService tasksService){
        this.tasksService = tasksService;
    }

    @GetMapping
    public List<TasksResponse>listar(){
        return tasksService.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TasksResponse>buscarPorId(@PathVariable Long id){
        TasksResponse tasks = tasksService.buscarPorId(id);
        return  ResponseEntity.ok(tasks);
    }

    @PostMapping
    public ResponseEntity<TasksResponse>crear(@Valid @RequestBody TasksRequest datos){
        TasksResponse creado = tasksService.crear(datos);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }


    @PutMapping("/{id}")
    public ResponseEntity<TasksResponse>actualizar(@PathVariable Long id, @Valid @RequestBody TasksRequest datos){
        TasksResponse actualizado = tasksService.actualizar(id, datos);
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>eliminar(@PathVariable Long id){
        tasksService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
