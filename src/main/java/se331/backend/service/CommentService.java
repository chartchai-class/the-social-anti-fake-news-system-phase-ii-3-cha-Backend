package se331.backend.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import se331.backend.entity.Comment;
import se331.backend.entity.News;

import java.util.List;
import java.util.Optional;

public interface CommentService {
    // --- READ ---
    List<Comment> getAllComments(boolean includeDeleted);
    Page<Comment> getCommentsByNews(News news, Pageable pageable, boolean includeDeleted);

    List<Comment> getDeletedComments();
    Page<Comment> getDeletedComments(Pageable pageable);
    Optional<Comment> getComment(Long id);
    Page<Comment> getDeletedCommentsByNews(Long newsId, Pageable pageable);

    // --- Vote ---
    Comment saveComment(Comment comment);

    // --- DELETE (soft) ---
    Comment deleteComment(Long id);


}