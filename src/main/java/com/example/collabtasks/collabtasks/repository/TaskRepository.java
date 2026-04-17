package com.example.collabtasks.collabtasks.repository;

import com.example.collabtasks.collabtasks.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByAssignedToId(Long userId);
}
