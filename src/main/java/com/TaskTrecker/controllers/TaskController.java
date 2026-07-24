package com.TaskTrecker.controllers;

import com.TaskTrecker.entities.Task;
import com.TaskTrecker.models.TaskDTO;
import com.TaskTrecker.services.TaskService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TaskController {
    private final TaskService taskService;

    TaskController(TaskService taskService){
        this.taskService = taskService;
    }

    @GetMapping("/tasks")
    List<Task> all() {
        return taskService.getAllTasks();
    }

    @PostMapping("/tasks")
    Task newTask(@Valid @RequestBody TaskDTO newTask){
        return taskService.createTask(newTask);
    }


    @PutMapping("/tasks/{id}/toggle")
    Task getTaskById(@PathVariable Long id){
        return taskService.toggleTaskStatus(id);
    }

    @DeleteMapping("/tasks/{id}")
        void deleteTaskById(@PathVariable Long id){
            taskService.deleteTask(id);
        }


}
