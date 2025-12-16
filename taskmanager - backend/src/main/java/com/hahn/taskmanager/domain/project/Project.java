package com.hahn.taskmanager.domain.project;

import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "projects")
public class Project {

    @Id
    private String id;

    @NotBlank
    private String title;

    private String description;

    // 🔑 lien logique vers User
    private String userId;

    private LocalDateTime createdAt = LocalDateTime.now();

    public Project() {}

    public Project(String title, String description, String userId) {
        this.title = title;
        this.description = description;
        this.userId = userId;
    }

    // ================= GETTERS / SETTERS =================

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
