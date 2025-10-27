package se331.backend.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import se331.backend.entity.Comment;
import se331.backend.entity.News;

import java.util.List;
import java.util.Optional;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findAllByNewsOrderByCreatedAtDesc(News news);

    Page<Comment> findAllByNewsOrderByCreatedAtDesc(News news, Pageable pageable);

    Optional<Comment> findByIdAndNews(Long id, News news);
    List<Comment> findByNewsIdAndIsDeleted(Long newsId, Boolean isDeleted);

    Page<Comment> findByNewsIdAndIsDeleted(Long newsId, Boolean isDeleted, Pageable pageable);
    Optional<Comment> findByNewsIdAndVoterId(Long newsId, Integer voterId);
}

