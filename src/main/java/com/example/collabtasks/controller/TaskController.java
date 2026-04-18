package com.example.collabtasks.controller;

import com.example.collabtasks.dto.TaskRequest;
import com.example.collabtasks.model.TaskStatus;
import com.example.collabtasks.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
@Tag(name = "Tasks", description = "Task management endpoints")
public class TaskController {

    @Autowired
    TaskService taskService;

    @PostMapping
    @Operation(summary = "Create a task", description = "Create a new task assigned to the specified user (USER or ADMIN)")
    @SecurityRequirement(name = "bearerAuth")
    public ResponseEntity<?> create(@RequestBody TaskRequest req,
                                    @Parameter(description = "User email") @RequestParam String email){
        return ResponseEntity.ok(taskService.create(req,email));
    }

    @GetMapping("/my")
    @Operation(summary = "Get user's tasks", description = "Retrieve all tasks assigned to the authenticated user")
    @SecurityRequirement(name = "bearerAuth")
    public ResponseEntity<?> myTasks(@Parameter(description = "User email") @RequestParam String email){
        return ResponseEntity.ok(taskService.getMyTasks(email));
    }

    @GetMapping("/all")
    @Operation(summary = "Get all tasks", description = "Retrieve all tasks in the system (ADMIN only)")
    @SecurityRequirement(name = "bearerAuth")
    public ResponseEntity<?> allTasks(){
        return ResponseEntity.ok(taskService.getAllTasks());
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Update task status", description = "Update the status of a task (only by assigned user)")
    @SecurityRequirement(name = "bearerAuth")
    public ResponseEntity<?> updateStatus(@PathVariable Long id,
                                          @Parameter(description = "New task status") @RequestParam TaskStatus status,
                                          @Parameter(description = "User email") @RequestParam String email){
        return ResponseEntity.ok(taskService.updateStatus(id, status, email));
    }
}
