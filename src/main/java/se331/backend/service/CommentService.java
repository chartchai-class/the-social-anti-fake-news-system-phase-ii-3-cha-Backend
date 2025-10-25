package se331.backend.service;

import se331.backend.entity.Comment;
import java.util.List;

public interface CommentService {
    List<Comment> getCommentsByNewsId(Long newsId);
    Comment save(Comment comment);
    void delete(Long id);
}