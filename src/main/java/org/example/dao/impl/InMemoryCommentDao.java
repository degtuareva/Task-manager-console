package org.example.dao.impl;

import org.example.dao.CommentDao;
import org.example.model.Comment;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Repository
public class InMemoryCommentDao implements CommentDao {
    private final Map<Long, Comment> storage = new HashMap<>();
    private long seq = 1L;

    @Override
    public Comment save(Comment comment) {
        Comment toSave = comment;
        if (comment.getId() == 0L) {
            toSave = new Comment(seq++, comment.getTaskId(),
                    comment.getAuthorId(), comment.getText());
        }
        storage.put(toSave.getId(), toSave);
        return toSave;
    }

    @Override
    public List<Comment> findByTaskId(long taskId) {
        return storage.values().stream()
                .filter(c -> c.getTaskId() == taskId)
                .collect(Collectors.toList());
    }
}
