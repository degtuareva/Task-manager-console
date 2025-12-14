package org.example.service;

import org.example.dao.CommentDao;
import org.example.dao.TaskDao;
import org.example.model.Comment;
import org.example.model.Task;
import org.example.model.TaskStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskDao taskDao;
    private final CommentDao commentDao;

    public TaskService(TaskDao taskDao, CommentDao commentDao) {
        this.taskDao = taskDao;
        this.commentDao = commentDao;
    }

    public Task createTask(String title, String description, TaskStatus status, Long assigneeId) {
        Task task = new Task(0L, title, description, status, assigneeId);
        return taskDao.save(task);
    }

    public List<Task> listAllTasks() {
        return taskDao.findAll();
    }

    public Optional<Task> findTask(Long id) {
        return taskDao.findById(id);
    }

    public List<Task> findByStatus(TaskStatus status) {
        return taskDao.findByStatus(status);
    }

    public Comment addComment(Long taskId, long authorId, String text) {
        Comment comment = new Comment(0L, taskId, authorId, text);
        return commentDao.save(comment);
    }
}
