package com.hahn.taskmanager.domain.task;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TaskRepository extends MongoRepository<Task, String> {

    List<Task> findByProjectId(String projectId);

    List<Task> findByUserId(String userId);

    long countByProjectIdAndStatus(String projectId, TaskStatus status);
}
