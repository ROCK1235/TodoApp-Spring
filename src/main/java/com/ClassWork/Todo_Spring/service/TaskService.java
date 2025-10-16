package com.ClassWork.Todo_Spring.service;

import com.ClassWork.Todo_Spring.Model.Status;
import com.ClassWork.Todo_Spring.Model.Task;
import com.ClassWork.Todo_Spring.exception.InvalidInputException;
import com.ClassWork.Todo_Spring.exception.TaskNotFound;
import com.ClassWork.Todo_Spring.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TaskService {
    @Autowired
    TaskRepository taskRepository;

    public Task getTaskById(int id) {
        return taskRepository.findById(id).orElseThrow(() ->new InvalidInputException("Task not found"));
    }
    public Task createTask(Task task) {
        return taskRepository.save(task);
    }
    public List<Task> getTaskStatus(Status status) {
        return taskRepository.findByStatus(status);
    }
    public List<Task> getOverdueTasks() {
        LocalDate today = LocalDate.now();

        return taskRepository.findAll().stream()
                .filter(task -> task.getStatus() == Status.PENDING
                        && task.getDueDate() != null
                        && task.getDueDate().isBefore(today))
                .toList();
    }
    public Task UpdateTask(int id,Task updatedTask) {
        Task existingTask=taskRepository.findById(id).get();
        existingTask.setName(updatedTask.getName());
        existingTask.setDescription(updatedTask.getDescription());
        existingTask.setDueDate(updatedTask.getDueDate());
        return taskRepository.save(existingTask);
    }
    public String deleteTaskById(int id) {
        if(!taskRepository.existsById(id)) {
            throw new InvalidInputException("Task not found");

        }
            taskRepository.deleteById(id);
            return "No task with id: " + id;
    }
    private void validateTask(Task task) {
        if (task.getName() == null || task.getName().trim().isEmpty()) {
            throw new TaskNotFound("Task title cannot be empty");
        }
        if (task.getDueDate() == null) {
            throw new TaskNotFound("Due date is required");
        }
    }
    public List<Task> sortedDueDateTasks() {

        return taskRepository.findAll(Sort.by(Sort.Direction.ASC, "dueDate"));
    }
    public List<Task>getTask(){

        return taskRepository.findAll();
    }


}
