package com.pragma.taskmanager;

import com.pragma.taskmanager.application.TaskService;
import com.pragma.taskmanager.domain.Task;
import com.pragma.taskmanager.infrastructure.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@SpringBootTest
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllTasks() {
        List<Task> tasks = Arrays.asList(new Task("Task 1", "Description 1"), new Task("Task 2", "Description 2"));
        when(taskRepository.findAll()).thenReturn(tasks);
        assertEquals(tasks, taskService.getAllTasks());
    }

    @Test
    void testGetTaskById() {
        Task task = new Task("Task 1", "Description 1");
        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));
        assertEquals(task, taskService.getTaskById(1L));
    }

    @Test
    void testCreateTask() {
        Task task = new Task("Task 1", "Description 1");
        when(taskRepository.save(task)).thenReturn(task);
        assertEquals(task, taskService.createTask(task));
    }

    @Test
    void testUpdateTask() {
        Task task = new Task("Task 1", "Description 1");
        when(taskRepository.save(task)).thenReturn(task);
        assertEquals(task, taskService.updateTask(task));
    }

    @Test
    void testDeleteTask() {
        doNothing().when(taskRepository).deleteById(1L);
        taskService.deleteTask(1L);
        verify(taskRepository, times(1)).deleteById(1L);
    }
}