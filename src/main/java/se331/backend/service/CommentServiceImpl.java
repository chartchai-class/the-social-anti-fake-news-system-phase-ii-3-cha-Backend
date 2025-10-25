package se331.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import se331.backend.entity.Comment;
import se331.backend.entity.News;
import se331.backend.repository.CommentRepository;
import se331.backend.repository.NewsRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {
    final CommentRepository commentRepository;
    final NewsRepository newsRepository;

    @Override
    public List<Comment> getCommentsByNewsId(Long newsId) {
        News news = newsRepository.findById(newsId).orElseThrow();
        return commentRepository.findAllByNewsOrderByCreatedAtDesc(news);
    }

    @Override
    public Comment save(Comment comment) {
        return commentRepository.save(comment);
    }

    @Override
    public void delete(Long id) {
        commentRepository.deleteById(id);
    }
}
