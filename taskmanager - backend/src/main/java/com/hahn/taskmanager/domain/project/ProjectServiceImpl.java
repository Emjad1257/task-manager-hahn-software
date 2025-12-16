package com.hahn.taskmanager.domain.project;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Override
    public Project createProject(String title, String description, String userId) {
        Project project = new Project(title, description, userId);
        return projectRepository.save(project);
    }

    @Override
    public List<Project> getUserProjects(String userId) {
        return projectRepository.findByUserId(userId);
    }

    @Override
    public Project getById(String id) {
        return projectRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteProject(String projectId) {
        projectRepository.deleteById(projectId);
    }
}
