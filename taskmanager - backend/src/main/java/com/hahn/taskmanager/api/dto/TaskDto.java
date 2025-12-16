package com.hahn.taskmanager.api.dto;

import com.hahn.taskmanager.domain.task.TaskStatus;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public class TaskDto {

    private String id;

    @NotBlank(message = "Title is required")
    private String title;

    private String description;
    private LocalDate dueDate;
    private TaskStatus status;

    // 🔑 MongoDB relations
    private String projectId;
    private String projectTitle;

    public TaskDto() {}

    // ✅ constructeur utilisé par TaskMapper
    public TaskDto(
            String id,
            String title,
            String description,
            LocalDate dueDate,
            TaskStatus status,
            String projectId,
            String projectTitle
    ) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.status = status;
        this.projectId = projectId;
        this.projectTitle = projectTitle;
    }

    // ================= GETTERS / SETTERS =================

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public TaskStatus getStatus() { return status; }
    public void setStatus(TaskStatus status) { this.status = status; }

    public String getProjectId() { return projectId; }
    public void setProjectId(String projectId) { this.projectId = projectId; }

    public String getProjectTitle() { return projectTitle; }
    public void setProjectTitle(String projectTitle) { this.projectTitle = projectTitle; }
}
