package org.example.dao.impl;

import org.example.dao.impl.InMemoryTaskDao;
import org.example.model.Task;
import org.example.model.TaskStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InMemoryTaskDaoTest {

    private InMemoryTaskDao taskDao;

    @BeforeEach
    void setUp() {
        taskDao = new InMemoryTaskDao();
    }

    @Test
    void save_assignsSequentialIds() {
        Task t1 = taskDao.save(new Task(0L, "t1", "d1", TaskStatus.TODO, null));
        Task t2 = taskDao.save(new Task(0L, "t2", "d2", TaskStatus.DONE, null));

        assertEquals(1L, t1.getId());
        assertEquals(2L, t2.getId());
    }

    @Test
    void findById_returnsSavedTask() {
        Task t1 = taskDao.save(new Task(0L, "t1", "d1", TaskStatus.TODO, null));

        Optional<Task> found = taskDao.findById(t1.getId());

        assertTrue(found.isPresent());
        assertEquals("t1", found.get().getTitle());
    }

    @Test
    void findAll_returnsAllTasks() {
        taskDao.save(new Task(0L, "t1", "d1", TaskStatus.TODO, null));
        taskDao.save(new Task(0L, "t2", "d2", TaskStatus.DONE, null));

        List<Task> all = taskDao.findAll();

        assertEquals(2, all.size());
    }

    @Test
    void findByStatus_filtersByStatus() {
        taskDao.save(new Task(0L, "t1", "d1", TaskStatus.TODO, null));
        taskDao.save(new Task(0L, "t2", "d2", TaskStatus.DONE, null));
        taskDao.save(new Task(0L, "t3", "d3", TaskStatus.TODO, null));

        List<Task> todos = taskDao.findByStatus(TaskStatus.TODO);

        assertEquals(2, todos.size());
        assertTrue(todos.stream().allMatch(t -> t.getStatus() == TaskStatus.TODO));
    }

    @Test
    void findByAssigneeId_filtersByAssignee() {
        taskDao.save(new Task(0L, "t1", "d1", TaskStatus.TODO, 1L));
        taskDao.save(new Task(0L, "t2", "d2", TaskStatus.DONE, 2L));
        taskDao.save(new Task(0L, "t3", "d3", TaskStatus.TODO, 1L));

        List<Task> assigned = taskDao.findByAssigneeId(1L);

        assertEquals(2, assigned.size());
        assertTrue(assigned.stream().allMatch(t -> t.getAssigneeId() == 1L));
    }
}
