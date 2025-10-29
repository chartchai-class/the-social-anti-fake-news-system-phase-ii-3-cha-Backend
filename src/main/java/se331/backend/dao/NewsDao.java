package se331.backend.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import se331.backend.entity.News;
import se331.backend.entity.NewsDTO;

public interface NewsDao {
    Integer getNewsSize();
    Page<News> getNewsList(Integer pageSize, Integer page);
    News getNews(Long id); // Finds only non-deleted
    News save(News news);
    Page<News> searchNews(String keyword, Pageable pageable);
    Page<News> getNewsByStatus(News.Status status, Pageable pageable);
    Page<News> searchNewsWithStatus(String keyword, News.Status status, Pageable pageable);
    void delete(Long id); // This method is actually unused now with soft delete
    Page<News> getDeletedNewsList(Integer pageSize, Integer page);
    News getDeletedNews(Long id); // Finds only deleted
    News findByIdEvenIfDeleted(Long id);
}

