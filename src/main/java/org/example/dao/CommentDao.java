package org.example.dao;

import org.example.model.Comment;

import java.util.List;

public interface CommentDao {
    Comment save(Comment comment);

    List<Comment> findByTaskId(long taskId);
}
