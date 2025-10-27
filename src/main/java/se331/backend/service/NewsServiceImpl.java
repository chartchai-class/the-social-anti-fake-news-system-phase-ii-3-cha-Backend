package se331.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import se331.backend.entity.Comment;
import se331.backend.entity.News;
import se331.backend.repository.CommentRepository;
import se331.backend.repository.NewsRepository; // Import correct NewsRepository
import se331.backend.security.user.User;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NewsServiceImpl implements NewsService {

    private final NewsRepository newsRepository;
    private final CommentRepository commentRepository;

    @Override
    public Integer getNewsSize() {
        return (int) newsRepository.count();
    }

    @Override
    public Page<News> getNewList(Integer pageSize, Integer page) {
        Pageable pageable = PageRequest.of(page - 1, pageSize);
        return newsRepository.findByIsDeleted(false, pageable);
    }

    @Override
    public News getNews(Long id) {
        return newsRepository.findByIdAndIsDeleted(id, false).orElse(null);
    }

    @Override
    public Page<News> searchNews(String name, Pageable pageable) {
        return newsRepository.findByTopicContainingIgnoreCaseOrShortDetailContainingIgnoreCaseOrReporterFirstnameContainingIgnoreCaseOrReporterLastnameContainingIgnoreCaseAndIsDeleted(
                name, name, name, name, false, pageable
        );
    }

    @Override
    @Transactional
    public News save(News news) {
        return newsRepository.save(news);
    }

    @Override
    @Transactional
    public News createNews(News news, User reporter) {
        news.setReporter(reporter);
        news.setIsDeleted(false);
        return newsRepository.save(news);
    }

    @Override
    @Transactional
    public void recalcVotesAndStatus(Long newsId) {
        News news = newsRepository.findById(newsId).orElse(null);
        if (news == null) {
            return;
        }

        List<Comment> comments = commentRepository.findByNewsIdAndIsDeleted(newsId, false);

        long fakeVotes = comments.stream().filter(c -> c.getVote() == Comment.VoteType.FAKE).count();
        long notFakeVotes = comments.stream().filter(c -> c.getVote() == Comment.VoteType.NOT_FAKE).count();

        news.setVotesFake(fakeVotes);
        news.setVotesNotFake(notFakeVotes);

        if (fakeVotes > notFakeVotes) {
            news.setStatus(News.Status.FAKE);
        } else if (notFakeVotes > fakeVotes) {
            news.setStatus(News.Status.NOT_FAKE);
        } else {
            news.setStatus(News.Status.UNDECIDED);
        }

        newsRepository.save(news);
    }

    @Override
    @Transactional
    public void deleteNews(Long id) {
        News news = newsRepository.findById(id).orElse(null);
        if (news != null) {
            news.setIsDeleted(true);
            List<Comment> comments = commentRepository.findByNewsIdAndIsDeleted(id, false);
            for (Comment comment : comments) {
                comment.setIsDeleted(true);
            }
            commentRepository.saveAll(comments);
            newsRepository.save(news);
        }
    }

    @Override
    public Page<News> getAllNews(Pageable pageable) {
        return this.getNewList(pageable.getPageSize(), pageable.getPageNumber() + 1);
    }

    @Override
    public News getNewsById(Long id) {
        return this.getNews(id);
    }
}

