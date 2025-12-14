package org.example.dao.impl;

import org.example.model.Comment;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InMemoryCommentDaoTest {

    private InMemoryCommentDao commentDao;

    @BeforeEach
    void setUp() {
        commentDao = new InMemoryCommentDao();
    }

    @Test
    void save_assignsSequentialIds() {
        Comment c1 = commentDao.save(new Comment(0L, 1L, 1L, "one"));
        Comment c2 = commentDao.save(new Comment(0L, 1L, 2L, "two"));

        assertEquals(1L, c1.getId());
        assertEquals(2L, c2.getId());
    }

    @Test
    void findByTaskId_returnsOnlyCommentsForThisTask() {
        commentDao.save(new Comment(0L, 1L, 1L, "one"));
        commentDao.save(new Comment(0L, 2L, 1L, "other"));
        commentDao.save(new Comment(0L, 1L, 2L, "two"));

        List<Comment> comments = commentDao.findByTaskId(1L);

        assertEquals(2, comments.size());
        assertTrue(comments.stream().allMatch(c -> c.getTaskId() == 1L));
    }
}
