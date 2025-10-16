package com.ClassWork.Todo_Spring.controller;
import com.ClassWork.Todo_Spring.Model.Task;
import com.ClassWork.Todo_Spring.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/V1/tasks")

public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping
    public Task CreateTask(@RequestBody Task task){
        return taskService.createTask(task);
    }
    @GetMapping
    public List<Task> getTasks(){
        return taskService.getTask();
    }
    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable int id) {
        return taskService.getTaskById(id);
    }

    @GetMapping("/overdue")
    public List<Task> getOverdueTasks(){
        return taskService.getOverdueTasks();
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable int id,@RequestBody Task task){
        return taskService.UpdateTask(id,task);

    }

    @DeleteMapping("/{id}")
    public String deleteTaskById(@PathVariable int id){
        return taskService.deleteTaskById(id);
    }

    @GetMapping("/sort")
    public List<Task> getSortedDueDateTasks(){
        return taskService.sortedDueDateTasks();
    }
//    @GetMapping("/status/{status}")
//    public List<Task> getTaskByStatus(@PathVariable String status) {
//        Status enumStatus;
//        try {
//            enumStatus = Status.valueOf(status.toUpperCase());
//        } catch (IllegalArgumentException e) {
//            return List.of(); // return empty list if invalid status
//        }
//        return taskService.getTaskStatus(enumStatus);
//    }



}
