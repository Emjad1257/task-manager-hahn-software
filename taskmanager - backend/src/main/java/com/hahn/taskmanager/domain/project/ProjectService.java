package com.hahn.taskmanager.domain.project;

import java.util.List;

public interface ProjectService {

    Project createProject(String title, String description, String userId);

    List<Project> getUserProjects(String userId);

    Project getById(String id);

    void deleteProject(String projectId);
}
