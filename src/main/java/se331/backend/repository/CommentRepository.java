package se331.backend.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import se331.backend.entity.Comment;
import se331.backend.entity.News;
import se331.backend.security.user.User;

import java.util.List;
import java.util.Optional;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    // ---- for user (only not deleted) ----
    List<Comment> findAllByIsDeletedFalseOrderByCreatedAtDesc();
    Page<Comment> findAllByIsDeletedFalseOrderByCreatedAtDesc(Pageable pageable);

    List<Comment> findAllByNewsAndIsDeletedFalseOrderByCreatedAtDesc(News news);
    Page<Comment> findAllByNewsAndIsDeletedFalseOrderByCreatedAtDesc(News news, Pageable pageable);

    boolean existsByVoterAndNews(User voter, News news);

    // ---- for admin (all comments) ----
    List<Comment> findAllByNewsOrderByCreatedAtDesc(News news);
    Page<Comment> findAllByNewsOrderByCreatedAtDesc(News news, Pageable pageable);

    // ---- get deleted comments ----
    List<Comment> findAllByIsDeletedTrueOrderByCreatedAtDesc();
    List<Comment> findAllByNewsAndIsDeletedTrueOrderByCreatedAtDesc(News news);

    Page<Comment> findAllByIsDeletedTrue(Pageable pageable);
    Page<Comment> findAllByNewsAndIsDeletedTrueOrderByCreatedAtDesc(News news, Pageable pageable);
}
