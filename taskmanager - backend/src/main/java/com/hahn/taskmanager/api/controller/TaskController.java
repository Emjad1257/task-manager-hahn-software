package com.hahn.taskmanager.api.controller;

import com.hahn.taskmanager.api.dto.TaskDto;
import com.hahn.taskmanager.api.mapper.TaskMapper;
import com.hahn.taskmanager.domain.project.Project;
import com.hahn.taskmanager.domain.project.ProjectService;
import com.hahn.taskmanager.domain.task.Task;
import com.hahn.taskmanager.domain.task.TaskService;
import com.hahn.taskmanager.domain.user.User;
import com.hahn.taskmanager.security.AuthUtil;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;
    private final ProjectService projectService;
    private final AuthUtil authUtil;
    private final TaskMapper taskMapper;

    public TaskController(
            TaskService taskService,
            ProjectService projectService,
            AuthUtil authUtil,
            TaskMapper taskMapper
    ) {
        this.taskService = taskService;
        this.projectService = projectService;
        this.authUtil = authUtil;
        this.taskMapper = taskMapper;
    }

    // ================= CREATE TASK =================
    @PostMapping("/project/{projectId}")
    public ResponseEntity<?> createTask(
            @PathVariable String projectId,
            @RequestBody @Valid TaskDto dto
    ) {
        User user = authUtil.getAuthenticatedUser();
        Project project = projectService.getById(projectId);

        if (project == null)
            return ResponseEntity.status(404).body("Project not found");

        if (!project.getUserId().equals(user.getId()))
            return ResponseEntity.status(403).body("Access denied");

        Task task = taskService.createTask(
                dto.getTitle(),
                dto.getDescription(),
                dto.getDueDate(),
                projectId,
                user.getId()
        );

        return ResponseEntity.ok(taskMapper.toDto(task));
    }

    // ================= GET TASKS BY PROJECT =================
    @GetMapping("/project/{projectId}")
    public ResponseEntity<?> getTasksByProject(@PathVariable String projectId) {
        User user = authUtil.getAuthenticatedUser();
        Project project = projectService.getById(projectId);

        if (project == null)
            return ResponseEntity.status(404).body("Project not found");

        if (!project.getUserId().equals(user.getId()))
            return ResponseEntity.status(403).body("Access denied");

        return ResponseEntity.ok(
                taskMapper.toDtoList(
                        taskService.getProjectTasks(projectId)
                )
        );
    }

    // ================= GET ALL USER TASKS =================
    @GetMapping
    public ResponseEntity<?> getAllUserTasks() {
        User user = authUtil.getAuthenticatedUser();

        return ResponseEntity.ok(
                taskMapper.toDtoList(
                        taskService.getAllTasksByUser(user.getId())
                )
        );
    }

    // ================= GET TASK BY ID =================
    @GetMapping("/{id}")
    public ResponseEntity<?> getTaskById(@PathVariable String id) {
        User user = authUtil.getAuthenticatedUser();
        Task task = taskService.getById(id);

        if (task == null)
            return ResponseEntity.status(404).body("Task not found");

        if (!task.getUserId().equals(user.getId()))
            return ResponseEntity.status(403).body("Access denied");

        return ResponseEntity.ok(taskMapper.toDto(task));
    }

    // ================= UPDATE TASK =================
    @PutMapping("/{id}")
    public ResponseEntity<?> updateTask(
            @PathVariable String id,
            @RequestBody @Valid TaskDto dto
    ) {
        User user = authUtil.getAuthenticatedUser();
        Task task = taskService.getById(id);

        if (task == null)
            return ResponseEntity.status(404).body("Task not found");

        if (!task.getUserId().equals(user.getId()))
            return ResponseEntity.status(403).body("Access denied");

        Task updated = taskService.updateTask(
                task,
                dto.getTitle(),
                dto.getDescription(),
                dto.getDueDate(),
                dto.getStatus()
        );

        return ResponseEntity.ok(taskMapper.toDto(updated));
    }

    // ================= DELETE TASK =================
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable String id) {
        User user = authUtil.getAuthenticatedUser();
        Task task = taskService.getById(id);

        if (task == null)
            return ResponseEntity.status(404).body("Task not found");

        if (!task.getUserId().equals(user.getId()))
            return ResponseEntity.status(403).body("Access denied");

        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}
