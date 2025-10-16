package com.ClassWork.Todo_Spring.exception;

public class TaskNotFound extends RuntimeException{
    public TaskNotFound(String message){
        super(message);
    }
}
