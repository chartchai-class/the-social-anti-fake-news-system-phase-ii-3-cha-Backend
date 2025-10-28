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
        return newsDao.searchNews(topic, pageable);
    }

    @Override
    public void deleteNews(Long id) {
        newsDao.delete(id);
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
        News.Status statusEnum;
        try {
            statusEnum = News.Status.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException e) {
            return Page.empty(pageable);
        }
        return newsDao.searchNewsWithStatus(keyword, statusEnum, pageable);
    }

}

