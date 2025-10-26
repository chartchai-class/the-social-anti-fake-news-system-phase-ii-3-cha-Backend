package se331.backend.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import se331.backend.entity.Comment;
import se331.backend.entity.News;

import java.util.List;
import java.util.Optional;

public interface CommentDao {
        // ------ read ------
        List<Comment> getAllComments();
        List<Comment> findAllByNews(News news);
        Page<Comment> findAllByNews(News news, Pageable pageable);
        Optional<Comment> findById(Long id);
        Optional<Comment> findByIdAndNews(Long id, News news);

        // ------ write ------
        Comment save(Comment comment);
        void deleteById(Long id);


}
