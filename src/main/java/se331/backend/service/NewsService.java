package se331.backend.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import se331.backend.entity.News;
import se331.backend.security.user.User;

public interface NewsService {

    Page<News> getAllNews(Pageable pageable);
    News getNewsById(Long id);


    News createNews(News news, User reporter);
    Page<News> searchNews(String keyword, Pageable pageable);


}
