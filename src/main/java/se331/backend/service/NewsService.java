package se331.backend.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import se331.backend.entity.News;
import se331.backend.security.user.User;

public interface NewsService {
    Integer getNewsSize();
    Page<News> getNewList(Integer pageSize, Integer page);
    News getNews(Long id);
    Page<News> searchNews(String name, Pageable pageable);
    News save(News news);
    Page<News> getNewsByStatus(String status, Pageable pageable);
    Page<News> searchNewsWithStatus(String keyword, String status, Pageable pageable);
    News createNews(News news, User reporter);
    void recalcVotesAndStatus(Long newsId);
    News deleteNews(Long id);
    Page<News> getDeletedNewsList(Integer pageSize, Integer page);
    News restoreNews(Long id);
}
