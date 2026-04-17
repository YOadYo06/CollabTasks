package com.example.collabtasks.service;

import com.example.collabtasks.dto.TaskRequest;
import com.example.collabtasks.dto.TaskResponse;
import com.example.collabtasks.model.Task;
import com.example.collabtasks.model.TaskStatus;
import com.example.collabtasks.model.User;
import com.example.collabtasks.repository.TaskRepository;
import com.example.collabtasks.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import java.nio.channels.AcceptPendingException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TaskService {
    @Autowired
    TaskRepository taskRepository;
    @Autowired
    UserRepository userRepository;

    public TaskResponse create(TaskRequest req, String email){
               User user = userRepository.findByEmail(email).orElseThrow(
                       () -> new RuntimeException("User not found")
               );
               Task task = new Task();
               task.setTitle(req.getTitle());
               task.setDescription(req.getDescription());
               task.setAssignedTo(user);
                taskRepository.save(task);
               TaskResponse taskResponse = new TaskResponse(task.getId(),
                       task.getTitle(),
                       task.getDescription(),
                       task.getStatus(),
                       task.getAssignedTo().getEmail());

               return taskResponse;

    }

    public List<TaskResponse> getMyTasks(String email) {
        User user = userRepository.findByEmail(email).orElseThrow(
                () -> new RuntimeException("User not found")
        );
        List<Task> tasks = taskRepository.findByAssignedToId(user.getId());
        return tasks.stream().map(task -> new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getAssignedTo().getEmail()
        )).toList();
    }

    public List<TaskResponse> getAllTasks(){
        List<Task> tasks = taskRepository.findAll();
        return tasks.stream().map(task -> new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getAssignedTo().getEmail()
        )).toList();
    }

    public TaskResponse updateStatus(Long taskId, TaskStatus status, String email) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        if (!task.getAssignedTo().getEmail().equals(email)) {
            throw new AcceptPendingException();
        }
        task.setStatus(status);
        taskRepository.save(task);
        TaskResponse taskResponse = new TaskResponse(task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getAssignedTo().getEmail());
        return taskResponse;
    }
}
