package com.example.collabtasks.service;

import com.example.collabtasks.dto.TaskResponse;
import com.example.collabtasks.model.Task;
import com.example.collabtasks.model.TaskStatus;
import com.example.collabtasks.model.User;
import com.example.collabtasks.repository.TaskRepository;
import com.example.collabtasks.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.nio.channels.AcceptPendingException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private TaskService taskService;

    private User user;
    private Task task;

    @BeforeEach
    void setUp() {
        user = new User();
        user.setId(1L);
        user.setEmail("test@example.com");
        user.setName("Test User");

        task = new Task();
        task.setId(1L);
        task.setTitle("Test Task");
        task.setDescription("Test Description");
        task.setStatus(TaskStatus.A_FAIRE);
        task.setAssignedTo(user);
    }

    @Test
    void testUpdateStatusSuccess() {
        // Arrange
        Long taskId = 1L;
        String email = "test@example.com";
        TaskStatus newStatus = TaskStatus.EN_COURS;

        when(taskRepository.findById(taskId)).thenReturn(Optional.of(task));
        when(taskRepository.save(task)).thenReturn(task);

        // Act
        TaskResponse result = taskService.updateStatus(taskId, newStatus, email);

        // Assert
        assertNotNull(result);
        assertEquals(newStatus, result.getStatus());
        assertEquals("Test Task", result.getTitle());
        assertEquals(email, result.getAssignedToEmail());
        verify(taskRepository, times(1)).findById(taskId);
        verify(taskRepository, times(1)).save(task);
    }

    @Test
    void testUpdateStatusNotFound() {
        // Arrange
        Long taskId = 999L;
        String email = "test@example.com";
        TaskStatus newStatus = TaskStatus.TERMINEE;

        when(taskRepository.findById(taskId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(RuntimeException.class, () -> {
            taskService.updateStatus(taskId, newStatus, email);
        });
        verify(taskRepository, times(1)).findById(taskId);
        verify(taskRepository, never()).save(any());
    }

    @Test
    void testUpdateStatusUnauthorized() {
        // Arrange
        Long taskId = 1L;
        String unauthorizedEmail = "unauthorized@example.com";
        TaskStatus newStatus = TaskStatus.EN_COURS;

        when(taskRepository.findById(taskId)).thenReturn(Optional.of(task));

        // Act & Assert
        assertThrows(AcceptPendingException.class, () -> {
            taskService.updateStatus(taskId, newStatus, unauthorizedEmail);
        });
        verify(taskRepository, times(1)).findById(taskId);
        verify(taskRepository, never()).save(any());
    }

    @Test
    void testUpdateStatusToTerminee() {
        // Arrange
        Long taskId = 1L;
        String email = "test@example.com";
        TaskStatus newStatus = TaskStatus.TERMINEE;

        when(taskRepository.findById(taskId)).thenReturn(Optional.of(task));
        when(taskRepository.save(task)).thenReturn(task);

        // Act
        TaskResponse result = taskService.updateStatus(taskId, newStatus, email);

        // Assert
        assertNotNull(result);
        assertEquals(TaskStatus.TERMINEE, result.getStatus());
        verify(taskRepository, times(1)).save(task);
    }
}
