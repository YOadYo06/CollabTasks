package com.example.collabtasks.controller;

import com.example.collabtasks.dto.TaskRequest;
import com.example.collabtasks.model.TaskStatus;
import com.example.collabtasks.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    TaskService taskService;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody TaskRequest req,@RequestParam  String email){
        return ResponseEntity.ok(taskService.create(req,email));
    }
    @GetMapping("/my")
    public ResponseEntity<?> myTasks(@RequestParam String email){
        return ResponseEntity.ok(taskService.getMyTasks(email));
    }
    @GetMapping("/all")
    public ResponseEntity<?> allTasks(){
        return ResponseEntity.ok(taskService.getAllTasks());
    }
    @PatchMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id,
                                          @RequestParam TaskStatus status,
                                          @RequestParam String email){
        return ResponseEntity.ok(taskService.updateStatus(id, status, email));

    }
}
