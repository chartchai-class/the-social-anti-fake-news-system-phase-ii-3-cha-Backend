package se331.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se331.backend.entity.Comment;
import se331.backend.entity.News;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findAllByNewsOrderByCreatedAtDesc(News news);
}
