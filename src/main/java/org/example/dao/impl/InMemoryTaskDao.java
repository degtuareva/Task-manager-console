package org.example.dao.impl;

import org.example.dao.TaskDao;
import org.example.model.Task;
import org.example.model.TaskStatus;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class InMemoryTaskDao implements TaskDao {

    private final Map<Long, Task> storage = new HashMap<>();
    private long seq = 1L;

    @Override
    public Task save(Task task) {
        Task toSave = task;

        if (task.getId() == 0L) {
            toSave = new Task(seq++, task.getTitle(), task.getDescription(),
                    task.getStatus(), task.getAssigneeId());
        }
        storage.put(toSave.getId(), toSave);
        return toSave;
    }

    @Override
    public Optional<Task> findById(long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Task> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public List<Task> findByStatus(TaskStatus status) {
        return storage.values().stream()
                .filter(t -> t.getStatus() == status)
                .collect(Collectors.toList());
    }

    @Override
    public List<Task> findByAssigneeId(long assigneeId) {
        return storage.values().stream()
                .filter(t -> Objects.equals(t.getAssigneeId(), assigneeId))
                .collect(Collectors.toList());
    }
}
