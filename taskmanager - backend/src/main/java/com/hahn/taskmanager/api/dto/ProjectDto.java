package com.hahn.taskmanager.api.dto;

import jakarta.validation.constraints.NotBlank;

public class ProjectDto {

    private String id;

    @NotBlank(message = "Title is required")
    private String title;

    private String description;

    public ProjectDto() {}

    // ✅ constructeur utilisé par ProjectMapper
    public ProjectDto(String id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
