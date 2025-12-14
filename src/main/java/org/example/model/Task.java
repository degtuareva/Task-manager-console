package org.example.model;

//Здесь SRP: каждая модель отвечает только за данные своей сущности
public class Task {
    private final long id;
    private final String title;
    private final String description;
    private TaskStatus status;
    private Long assigneeId;

    public Task(long id, String title, String description, TaskStatus status, Long assigneeId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.assigneeId = assigneeId;
    }

    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public Long getAssigneeId() {
        return assigneeId;
    }
}
