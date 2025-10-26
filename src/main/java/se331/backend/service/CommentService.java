package se331.backend.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import se331.backend.entity.Comment;
import java.util.List;

public interface CommentService {
    // ------READ--------
    List<Comment> getAllComments();
    Page<Comment> getComment(Long newsId, Pageable pageable);
    List<Comment> getCommentByNewsId(Long id);
    Comment getCommentById(Long id);
    Comment save(Comment comment);

    // ------WRITE-------
    void delete(Long id);
}