package com.ClassWork.Todo_Spring.repository;
import java.util.List;
import com.ClassWork.Todo_Spring.Model.Status;
import com.ClassWork.Todo_Spring.Model.Task;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task,Integer> {
    List<Task> findByStatus(Status status);
    List<Task> findAll(Sort sort);

}
