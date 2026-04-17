package com.example.collabtasks.collabtasks.service;

import com.example.collabtasks.collabtasks.dto.TaskRequest;
import com.example.collabtasks.collabtasks.model.Task;
import com.example.collabtasks.collabtasks.model.TaskStatus;
import com.example.collabtasks.collabtasks.model.User;
import com.example.collabtasks.collabtasks.repository.TaskRepository;
import com.example.collabtasks.collabtasks.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.nio.channels.AcceptPendingException;
import java.util.List;

@Service
public class TaskService {
    @Autowired
    TaskRepository taskRepository;
    @Autowired
    UserRepository userRepository;

    public Task create(TaskRequest req, String email){
               User user = userRepository.findByEmail(email).orElseThrow(
                       () -> new RuntimeException("User not found")
               );
               Task task = new Task();
               task.setTitle(req.getTitle());
               task.setDescription(req.getDescription());
               task.setAssignedTo(user);

               return taskRepository.save(task);

    }

    public List<Task> getMyTasks(String email) {
        User user = userRepository.findByEmail(email).orElseThrow(
                () -> new RuntimeException("User not found")
        );
        return taskRepository.findByAssignedToId(user.getId());
    }

    public List<Task> getAllTasks(){
        return  taskRepository.findAll();
    }

    public Task updateStatus(Long taskId, TaskStatus status, String email) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        if (!task.getAssignedTo().getEmail().equals(email)) {
            throw new AccessDeniedException("Not your task");
        }
        task.setStatus(status);
        return taskRepository.save(task);
    }
}
