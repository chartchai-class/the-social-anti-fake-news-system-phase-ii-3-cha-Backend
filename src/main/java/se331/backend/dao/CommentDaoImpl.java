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
    public List<Comment> getAllComments() {
        return commentRepository.findAll();
    }

    @Override
    public List<Comment> findAllByNews(News news) {
        return commentRepository.findAllByNewsOrderByCreatedAtDesc(news);
    }

    @Override
    public Page<Comment> findAllByNews(News news, Pageable pageable) {
        return commentRepository.findAllByNewsOrderByCreatedAtDesc(news,pageable);
    }

    @Override
    public Optional<Comment> findByIdAndNews(Long id, News news) {
        return commentRepository.findByIdAndNews(id, news);
    }

    @Override
    public Optional<Comment> findById(Long id) {
        return commentRepository.findById(id);
    }

    @Override
    public Comment save(Comment comment) {
        return commentRepository.save(comment);
    }

    @Override
    public void deleteById(Long id) {
        commentRepository.deleteById(id);
    }
}
