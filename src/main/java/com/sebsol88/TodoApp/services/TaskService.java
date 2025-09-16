package com.sebsol88.TodoApp.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sebsol88.TodoApp.model.Task;

/* Debe usarte @Service para que sea un serivicio y poder utilizar el repositorio */
@Service
public class TaskService {
    private final TaskRepository repo;

    public TaskService(TaskRepository repo){
        this.repo = repo;
    }

    public List<Task> obtenerTasks(){
        List<Task> tasks = repo.findAll();
        return tasks;
    }

    public Task agregar(String descripcion){
        Task task = new Task();
        task.setDescripcion(descripcion);
        return repo.save(task);
    }

    public void completas (Long id){
        Task task = repo.findById(id).orElseThrow();
        task.setCompletada(true);
        repo.save(task);
    }
    
    public void eliminar(Long id){
        repo.deleteById(id);
    }
}
