package com.hahn.taskmanager.domain.task;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public Task createTask(
            String title,
            String description,
            LocalDate dueDate,
            String projectId,
            String userId
    ) {
        Task task = new Task(title, description, dueDate, projectId, userId);
        return taskRepository.save(task);
    }

    @Override
    public List<Task> getProjectTasks(String projectId) {
        return taskRepository.findByProjectId(projectId);
    }

    @Override
    public Task getById(String id) {
        return taskRepository.findById(id).orElse(null);
    }

    @Override
    public Task updateTask(
            Task task,
            String title,
            String description,
            LocalDate dueDate,
            TaskStatus status
    ) {
        task.setTitle(title);
        task.setDescription(description);
        task.setDueDate(dueDate);
        task.setStatus(status);

        return taskRepository.save(task);
    }

    @Override
    public void deleteTask(String taskId) {
        taskRepository.deleteById(taskId);
    }

    @Override
    public List<Task> getAllTasksByUser(String userId) {
        return taskRepository.findByUserId(userId);
    }
}
