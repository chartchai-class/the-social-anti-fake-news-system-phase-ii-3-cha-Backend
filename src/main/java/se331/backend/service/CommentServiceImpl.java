package se331.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import se331.backend.dao.CommentDao;
import se331.backend.dao.NewsDao;
import se331.backend.entity.Comment;
import se331.backend.entity.News;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {
    final CommentDao commentDao;
    final NewsDao newsDao;
    final NewsService newsService;

    @Override
    public List<Comment> getAllComments() {
        return commentDao.getAllComments();
    }

    @Override
    public List<Comment> getCommentByNewsId(Long newId) {
        News news = newsDao.getNews(newId);
        if (news == null) throw new RuntimeException("News not found");

        return commentDao.findAllByNews(news);
    }

    @Override
    public Page<Comment> getComment(Long newId, Pageable pageable) {
        News news = newsDao.getNews(newId);
        if (news == null) throw new RuntimeException("News not found");
        return commentDao.findAllByNews(news, pageable);
    }

    @Override
    public Comment getCommentById(Long id) {
        return commentDao.findById(id).orElse(null);
    }

    @Override
    public Comment save(Comment comment) {
        News news = comment.getNews();
        if (news == null) throw new RuntimeException("News not set for comment");

        Comment saved = commentDao.save(comment);
        newsService.recalcVotesAndStatus(news.getId());

        return saved;
    }

    @Override
    public void delete(Long id) {
        Comment comment = commentDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Comment not found"));

        News news = comment.getNews();
        commentDao.deleteById(comment.getId());

        if (news != null) {
            newsService.recalcVotesAndStatus(news.getId());
        }
    }

}
