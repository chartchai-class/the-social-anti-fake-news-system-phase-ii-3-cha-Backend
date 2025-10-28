package se331.backend.dao;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import se331.backend.entity.Comment;
import se331.backend.entity.News;
import se331.backend.repository.CommentRepository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
@Profile("db")
public class CommentDaoImpl implements CommentDao {
    final CommentRepository commentRepository;

    @Override
    public List<Comment> getAllComments(boolean includeDeleted) {
        return includeDeleted
                ? commentRepository.findAll()
                : commentRepository.findAllByIsDeletedFalseOrderByCreatedAtDesc();
    }

    @Override
    public List<Comment> findAllByNews(News news, boolean includeDeleted) {
        return includeDeleted
                ? commentRepository.findAllByNewsOrderByCreatedAtDesc(news)
                : commentRepository.findAllByNewsAndIsDeletedFalseOrderByCreatedAtDesc(news);
    }

    @Override
    public Page<Comment> findAllByNews(News news, Pageable pageable, boolean includeDeleted) {
        return includeDeleted
                ? commentRepository.findAllByNewsOrderByCreatedAtDesc(news, pageable)
                : commentRepository.findAllByNewsAndIsDeletedFalseOrderByCreatedAtDesc(news, pageable);
    }

    @Override
    public List<Comment> findDeleted() {
        return commentRepository.findAllByIsDeletedTrueOrderByCreatedAtDesc();
    }

    @Override
    public Page<Comment> findDeleted(Pageable pageable) {
        return commentRepository.findAllByIsDeletedTrue(pageable);
    }

    @Override
    public Page<Comment> findDeletedByNews(News news, Pageable pageable) {
        return commentRepository.findAllByNewsAndIsDeletedTrueOrderByCreatedAtDesc(news, pageable);
    }

    @Override
    public Optional<Comment> findById(Long id) {
        return commentRepository.findById(id);
    }

    @Override
    public Comment save(Comment comment) {
        return commentRepository.save(comment);
    }
}

