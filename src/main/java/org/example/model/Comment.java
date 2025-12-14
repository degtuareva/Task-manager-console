package org.example.model;

//Здесь SRP: каждая модель отвечает только за данные своей сущности
public class Comment {
    private final long id;
    private final long TaskId;
    private final long authorId;
    private final String text;

    public Comment(long id, long taskId, long authorId, String text) {
        this.id = id;
        TaskId = taskId;
        this.authorId = authorId;
        this.text = text;
    }

    public long getId() {
        return id;
    }

    public long getTaskId() {
        return TaskId;
    }

    public long getAuthorId() {
        return authorId;
    }

    public String getText() {
        return text;
    }
}
