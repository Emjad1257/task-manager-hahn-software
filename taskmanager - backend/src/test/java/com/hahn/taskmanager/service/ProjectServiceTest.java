package com.hahn.taskmanager.service;

import com.hahn.taskmanager.domain.project.Project;
import com.hahn.taskmanager.domain.project.ProjectRepository;
import com.hahn.taskmanager.domain.project.ProjectService;
import com.hahn.taskmanager.domain.project.ProjectServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProjectServiceTest {

    private ProjectRepository projectRepository;
    private ProjectService projectService;

    @BeforeEach
    void setup() {
        projectRepository = mock(ProjectRepository.class);
        projectService = new ProjectServiceImpl(projectRepository);
    }

    @Test
    void testCreateProject() {
        String userId = "user123";
        Project saved = new Project("Title", "Desc", userId);

        when(projectRepository.save(any(Project.class)))
                .thenReturn(saved);

        Project result = projectService.createProject(
                "Title",
                "Desc",
                userId
        );

        assertNotNull(result);
        assertEquals("Title", result.getTitle());
        assertEquals(userId, result.getUserId());
    }

    @Test
    void testGetUserProjects() {
        String userId = "user123";
        Project p1 = new Project("P1", "D1", userId);
        Project p2 = new Project("P2", "D2", userId);

        when(projectRepository.findByUserId(userId))
                .thenReturn(List.of(p1, p2));

        List<Project> projects = projectService.getUserProjects(userId);

        assertEquals(2, projects.size());
    }

    @Test
    void testGetByIdFound() {
        Project project = new Project("X", "Y", "user123");
        project.setId("proj1");

        when(projectRepository.findById("proj1"))
                .thenReturn(Optional.of(project));

        Project result = projectService.getById("proj1");

        assertNotNull(result);
        assertEquals("proj1", result.getId());
    }

    @Test
    void testGetByIdNotFound() {
        when(projectRepository.findById("unknown"))
                .thenReturn(Optional.empty());

        Project result = projectService.getById("unknown");

        assertNull(result);
    }
}
