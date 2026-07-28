package com.TaskTrecker.exceptions;

public class TaskNotFoundException extends RuntimeException{
    public TaskNotFoundException(Long id){
        super("Task is not found " + id);
    }
}
