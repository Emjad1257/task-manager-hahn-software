package com.hahn.taskmanager.domain.task;

import java.time.LocalDate;
import java.util.List;

public interface TaskService {

    Task createTask(
            String title,
            String description,
            LocalDate dueDate,
            String projectId,
            String userId
    );

    List<Task> getProjectTasks(String projectId);

    Task getById(String id);

    Task updateTask(
            Task task,
            String title,
            String description,
            LocalDate dueDate,
            TaskStatus status
    );

    void deleteTask(String taskId);

    List<Task> getAllTasksByUser(String userId);
}
