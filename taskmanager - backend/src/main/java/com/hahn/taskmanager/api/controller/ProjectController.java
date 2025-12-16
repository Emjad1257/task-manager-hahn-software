package com.hahn.taskmanager.api.controller;

import com.hahn.taskmanager.api.dto.ProjectDto;
import com.hahn.taskmanager.api.dto.ProjectProgressDto;
import com.hahn.taskmanager.api.mapper.ProjectMapper;
import com.hahn.taskmanager.domain.project.Project;
import com.hahn.taskmanager.domain.project.ProjectService;
import com.hahn.taskmanager.domain.task.TaskService;
import com.hahn.taskmanager.domain.task.TaskStatus;
import com.hahn.taskmanager.domain.user.User;
import com.hahn.taskmanager.security.AuthUtil;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;
    private final TaskService taskService;
    private final AuthUtil authUtil;
    private final ProjectMapper projectMapper;

    public ProjectController(
            ProjectService projectService,
            TaskService taskService,
            AuthUtil authUtil,
            ProjectMapper projectMapper
    ) {
        this.projectService = projectService;
        this.taskService = taskService;
        this.authUtil = authUtil;
        this.projectMapper = projectMapper;
    }

    // ================= CREATE PROJECT =================
    @PostMapping
    public ResponseEntity<ProjectDto> createProject(@RequestBody @Valid ProjectDto dto) {
        User user = authUtil.getAuthenticatedUser();

        Project project = projectService.createProject(
                dto.getTitle(),
                dto.getDescription(),
                user.getId()
        );

        return ResponseEntity.ok(projectMapper.toDto(project));
    }

    // ================= GET USER PROJECTS =================
    @GetMapping
    public ResponseEntity<List<ProjectDto>> getUserProjects() {
        User user = authUtil.getAuthenticatedUser();

        return ResponseEntity.ok(
                projectMapper.toDtoList(
                        projectService.getUserProjects(user.getId())
                )
        );
    }

    // ================= GET PROJECT DETAILS =================
    @GetMapping("/{id}")
    public ResponseEntity<?> getProjectDetails(@PathVariable String id) {
        User user = authUtil.getAuthenticatedUser();
        Project project = projectService.getById(id);

        if (project == null)
            return ResponseEntity.status(404).body("Project not found");

        if (!project.getUserId().equals(user.getId()))
            return ResponseEntity.status(403).body("Access denied");

        return ResponseEntity.ok(projectMapper.toDto(project));
    }

    // ================= DELETE PROJECT =================
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProject(@PathVariable String id) {
        User user = authUtil.getAuthenticatedUser();
        Project project = projectService.getById(id);

        if (project == null)
            return ResponseEntity.status(404).body("Project not found");

        if (!project.getUserId().equals(user.getId()))
            return ResponseEntity.status(403).body("Access denied");

        projectService.deleteProject(id);
        return ResponseEntity.noContent().build();
    }

    // ================= PROJECT PROGRESS =================
    @GetMapping("/{id}/progress")
    public ResponseEntity<?> getProgress(@PathVariable String id) {
        User user = authUtil.getAuthenticatedUser();
        Project project = projectService.getById(id);

        if (project == null)
            return ResponseEntity.status(404).body("Project not found");

        if (!project.getUserId().equals(user.getId()))
            return ResponseEntity.status(403).body("Access denied");

        long total = taskService.getProjectTasks(id).size();
        long done = taskService.getProjectTasks(id).stream()
                .filter(t -> t.getStatus() == TaskStatus.DONE)
                .count();

        double percent = total == 0 ? 0.0 : (done * 100.0 / total);

        return ResponseEntity.ok(
                new ProjectProgressDto(total, done, percent)
        );
    }
}
