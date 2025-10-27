package se331.backend.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import se331.backend.entity.News;
import se331.backend.security.user.User;

public interface NewsService {

    Page<News> getAllNews(Pageable pageable);

    News getNewsById(Long id);

    @Transactional
    News save(News news);

    News createNews(News news, User reporter);

    Integer getNewsSize();

    Page<News> getNewList(Integer pageSize, Integer page);

    News getNews(Long id);

    Page<News> searchNews(String keyword, Pageable pageable);

    void deleteNews(Long id);

    void recalcVotesAndStatus(Long newsId);
}

