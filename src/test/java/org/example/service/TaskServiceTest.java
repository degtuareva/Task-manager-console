package org.example.service;

import org.example.dao.impl.InMemoryCommentDao;
import org.example.dao.impl.InMemoryTaskDao;
import org.example.model.Comment;
import org.example.model.Task;
import org.example.model.TaskStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class TaskServiceTest {

    private TaskService taskService;
    private InMemoryTaskDao taskDao;
    private InMemoryCommentDao commentDao;

    @BeforeEach
    void setUp() {
        taskDao = new InMemoryTaskDao();
        commentDao = new InMemoryCommentDao();
        taskService = new TaskService(taskDao, commentDao);
    }

    @Test
    void createTask_assignsIdAndStatus() {
        Task task = taskService.createTask("Test", "Desc", TaskStatus.TODO, null);

        assertNotNull(task);
        assertTrue(task.getId() > 0);
        assertEquals(TaskStatus.TODO, task.getStatus());
    }

    @Test
    void listAllTasks_returnsAllCreatedTasks() {
        taskService.createTask("t1", "d1", TaskStatus.TODO, null);
        taskService.createTask("t2", "d2", TaskStatus.IN_PROGRESS, null);

        List<Task> tasks = taskService.listAllTasks();

        assertEquals(2, tasks.size());
    }

    @Test
    void findTask_returnsEmptyForUnknownId() {
        Optional<Task> result = taskService.findTask(999L);

        assertTrue(result.isEmpty());
    }

    @Test
    void findByStatus_returnsOnlyTasksWithThisStatus() {
        taskService.createTask("t1", "d1", TaskStatus.TODO, null);
        taskService.createTask("t2", "d2", TaskStatus.IN_PROGRESS, null);
        taskService.createTask("t3", "d3", TaskStatus.TODO, null);

        List<Task> todos = taskService.findByStatus(TaskStatus.TODO);

        assertEquals(2, todos.size());
        assertTrue(todos.stream().allMatch(t -> t.getStatus() == TaskStatus.TODO));
    }

    @Test
    void addComment_savesCommentLinkedToTask() {
        Task task = taskService.createTask("t1", "d1", TaskStatus.TODO, null);

        Comment comment = taskService.addComment(task.getId(), 1L, "text");

        assertNotNull(comment);
        assertTrue(comment.getId() > 0);
        assertEquals(task.getId(), comment.getTaskId());
        assertEquals(1L, comment.getAuthorId());
        assertEquals("text", comment.getText());
    }
}
