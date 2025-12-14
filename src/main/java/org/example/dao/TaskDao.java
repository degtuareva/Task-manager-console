package org.example.dao;

import org.example.model.Task;
import org.example.model.TaskStatus;

import java.util.List;
import java.util.Optional;

public interface TaskDao {
    Task save(Task task);

    Optional<Task> findById(long id);

    List<Task> findAll();

    List<Task> findByStatus(TaskStatus status);

    List<Task> findByAssigneeId(long assigneeId);
}
