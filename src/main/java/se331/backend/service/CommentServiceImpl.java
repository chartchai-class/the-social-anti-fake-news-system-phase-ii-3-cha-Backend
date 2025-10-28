package se331.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import se331.backend.dao.CommentDao;
import se331.backend.dao.NewsDao;
import se331.backend.entity.Comment;
import se331.backend.entity.News;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {
    final CommentDao commentDao;
    final NewsDao newsDao;
    final NewsService newsService;

    @Override
    public List<Comment> getAllComments(boolean includeDeleted) {
        return commentDao.getAllComments(includeDeleted);
    }

    @Override
    public Page<Comment> getCommentsByNews(News news, Pageable pageable, boolean includeDeleted) {
        return commentDao.findAllByNews(news, pageable, includeDeleted);
    }

    @Override
    public List<Comment> getDeletedComments() {
        return commentDao.findDeleted();
    }

    @Override
    public Page<Comment> getDeletedComments(Pageable pageable) {
        return commentDao.findDeleted(pageable);
    }

    @Override
    public Page<Comment> getDeletedCommentsByNews(Long newsId, Pageable pageable) {
        News news = newsDao.getNews(newsId);
        if (news == null) throw new RuntimeException("News not found");
        return commentDao.findDeletedByNews(news, pageable);
    }

    @Override
    public Optional<Comment> getComment(Long id) {
        return commentDao.findById(id);
    }

    @Override
    @Transactional
    public Comment saveComment(Comment comment) {
        Comment saved = commentDao.save(comment);
        News news = saved.getNews();

        if (saved.getVote() == Comment.VoteType.FAKE)
            news.setVotesFake(news.getVotesFake() + 1);
        else if (saved.getVote() == Comment.VoteType.NOT_FAKE)
            news.setVotesNotFake(news.getVotesNotFake() + 1);

        newsService.recalcVotesAndStatus(news.getId());
        return saved;
    }

    @Override
    @Transactional
    public Comment deleteComment(Long id) {
        Optional<Comment> commentOpt = commentDao.findById(id);
        if (commentOpt.isEmpty()) {
            throw new RuntimeException("Comment not found");
        }

        Comment comment = commentOpt.get();
        News news = comment.getNews();

        if (comment.getVote() == Comment.VoteType.FAKE && news.getVotesFake() > 0)
            news.setVotesFake(news.getVotesFake() - 1);
        else if (comment.getVote() == Comment.VoteType.NOT_FAKE && news.getVotesNotFake() > 0)
            news.setVotesNotFake(news.getVotesNotFake() - 1);

        comment.setIsDeleted(true);
        Comment deleted = commentDao.save(comment);

        newsService.recalcVotesAndStatus(news.getId());
        return deleted;
    }

}
