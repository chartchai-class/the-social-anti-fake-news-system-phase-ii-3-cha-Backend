package se331.backend.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import se331.backend.entity.News;
import se331.backend.security.user.User;
import java.util.List;
public interface NewsService {
    Integer getNewsSize();
    Page<News> getNewList(Integer pageSize, Integer page);
    News getNews(Long id);
    Page<News> searchNews(String name, Pageable pageable);
    News save(News news);

    News createNews(News news, User reporter);

}
