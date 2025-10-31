package se331.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import se331.backend.dao.CommentDao;
import se331.backend.dao.NewsDao;
import se331.backend.entity.Comment;
import se331.backend.entity.News;
import se331.backend.security.user.User;


@Service
@RequiredArgsConstructor
public class NewsServiceImpl implements NewsService {
    final NewsDao newsDao;
    final CommentDao commentDao;

    @Override
    public Integer getNewsSize() {
        return newsDao.getNewsSize();
    }

    @Override
    public Page<News> getNewList(Integer pageSize, Integer page) {
        return newsDao.getNewsList(pageSize, page);
    }

    @Override
    public News getNews(Long id) {
        return newsDao.getNews(id);
    }

    @Override
    @Transactional
    public News createNews(News news, User reporter) {
        news.setReporter(reporter);
        return newsDao.save(news);
    }

    @Override
    @Transactional
    public News save(News news) {
        return newsDao.save(news);
    }

    @Override
    public Page<News> searchNews(String topic, Pageable pageable) {
        if (topic == null || topic.isBlank()) {
            return newsDao.getNewsList(pageable.getPageSize(), pageable.getPageNumber() + 1);
        }

        String normalized = topic.trim().toLowerCase();

        if (normalized.contains("fake") && !normalized.contains("not")) {
            topic = "FAKE";
        } else if (normalized.contains("not fake") || normalized.contains("notfake") ||
                normalized.contains("not_fake")) {
            topic = "NOT_FAKE";
        }

        return newsDao.searchNews(topic, pageable);
    }

    @Override
    @Transactional
    public void recalcVotesAndStatus(Long newsId) {
        News news = newsDao.findByIdEvenIfDeleted(newsId);
        if (news == null) return;

        long fake = news.getVotesFake();
        long notFake = news.getVotesNotFake();

        if (!news.getIsDeleted()) {
            if (fake > notFake) news.setStatus(News.Status.FAKE);
            else if (notFake > fake) news.setStatus(News.Status.NOT_FAKE);
            else news.setStatus(News.Status.UNDECIDED);
        }

        newsDao.save(news);
    }

    @Override
    @Transactional
    public News deleteNews(Long id) {
        News news = newsDao.findByIdEvenIfDeleted(id);
        if (news == null || news.getIsDeleted()) { // Check if already deleted
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "News not found or already deleted");
        }
        news.setIsDeleted(true);
        return newsDao.save(news);
    }

    @Override
    public Page<News> getNewsByStatus(String status, Pageable pageable) {
        News.Status statusEnum;
        try {
            statusEnum = News.Status.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException e) {
            return Page.empty(pageable);
        }
        return newsDao.getNewsByStatus(statusEnum, pageable);
    }

    @Override
    public Page<News> searchNewsWithStatus(String keyword, String status, Pageable pageable) {
        if (keyword == null) keyword = "";

        String normalized = keyword.trim().toLowerCase();

        if (normalized.contains("fake") && !normalized.contains("not")) {
            keyword = "FAKE";
        } else if (normalized.contains("not fake") || normalized.contains("notfake") ||
                normalized.contains("not_fake")) {
            keyword = "NOT_FAKE";
        }

        News.Status statusEnum;
        try {
            statusEnum = News.Status.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException e) {
            return Page.empty(pageable);
        }

        return newsDao.searchNewsWithStatus(keyword, statusEnum, pageable);
    }


    @Override
    public Page<News> getDeletedNewsList(Integer pageSize, Integer page) {
        return newsDao.getDeletedNewsList(pageSize, page);
    }

    @Override
    @Transactional
    public News restoreNews(Long id) {
        News news = newsDao.findByIdEvenIfDeleted(id);
        if (news == null || !news.getIsDeleted()) {
            return null;
        }
        news.setIsDeleted(false);
         recalcVotesAndStatus(id); // Call this if wanted to status updated immediately
        return newsDao.save(news);
    }
}

