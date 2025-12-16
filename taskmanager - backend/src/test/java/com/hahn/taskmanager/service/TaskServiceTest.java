package com.hahn.taskmanager.service;

import com.hahn.taskmanager.domain.task.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TaskServiceTest {

    private TaskRepository taskRepository;
    private TaskService taskService;

    @BeforeEach
    void setup() {
        taskRepository = mock(TaskRepository.class);
        taskService = new TaskServiceImpl(taskRepository);
    }

    // ================= CREATE =================
    @Test
    void testCreateTask() {
        String projectId = "project1";
        String userId = "user1";

        Task saved = new Task(
                "Task A",
                "Desc A",
                LocalDate.now(),
                projectId,
                userId
        );

        when(taskRepository.save(any(Task.class)))
                .thenReturn(saved);

        Task result = taskService.createTask(
                "Task A",
                "Desc A",
                LocalDate.now(),
                projectId,
                userId
        );

        assertNotNull(result);
        assertEquals("Task A", result.getTitle());
        assertEquals(TaskStatus.TODO, result.getStatus());
        assertEquals(projectId, result.getProjectId());
        assertEquals(userId, result.getUserId());
    }

    // ================= READ =================
    @Test
    void testGetProjectTasks() {
        Task t1 = new Task();
        Task t2 = new Task();

        when(taskRepository.findByProjectId("project1"))
                .thenReturn(List.of(t1, t2));

        List<Task> tasks = taskService.getProjectTasks("project1");

        assertEquals(2, tasks.size());
    }

    @Test
    void testGetByIdFound() {
        Task task = new Task();
        task.setId("task1");

        when(taskRepository.findById("task1"))
                .thenReturn(Optional.of(task));

        Task result = taskService.getById("task1");

        assertNotNull(result);
        assertEquals("task1", result.getId());
    }

    @Test
    void testGetByIdNotFound() {
        when(taskRepository.findById("unknown"))
                .thenReturn(Optional.empty());

        Task result = taskService.getById("unknown");

        assertNull(result);
    }

    // ================= UPDATE =================
    @Test
    void testUpdateTask() {
        Task task = new Task();
        task.setStatus(TaskStatus.TODO);

        when(taskRepository.save(task))
                .thenReturn(task);

        Task result = taskService.updateTask(
                task,
                "Updated title",
                "Updated description",
                LocalDate.now(),
                TaskStatus.IN_PROGRESS
        );

        assertEquals("Updated title", result.getTitle());
        assertEquals(TaskStatus.IN_PROGRESS, result.getStatus());
    }
}
