package se331.backend.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import se331.backend.entity.Comment;
import se331.backend.entity.News;

import java.util.List;
import java.util.Optional;

public interface CommentDao {
        // ------ read ------
        List<Comment> getAllComments(boolean includeDeleted);
        List<Comment> findAllByNews(News news, boolean includeDeleted);
        Page<Comment> findAllByNews(News news, Pageable pageable, boolean includeDeleted);
        List<Comment> findDeleted();
        Page<Comment> findDeleted(Pageable pageable);
        Page<Comment> findDeletedByNews(News news, Pageable pageable);
        Optional<Comment> findById(Long id);

        // ------ write ------
        Comment save(Comment comment);


}
