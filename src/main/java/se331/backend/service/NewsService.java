package se331.backend.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import se331.backend.entity.News;
import se331.backend.security.user.User;

public interface NewsService {
    /**
     * Get a paginated list of all news items.
     * @param pageable Paging information.
     * @return A page of News.
     */
    Page<News> getAllNews(Pageable pageable);

    /**
     * Get a single news item by its ID.
     * @param id The ID of the news item.
     * @return The News object, or null if not found.
     */
    News getNewsById(Long id);

    /**
     * Create a new news item.
     * @param news The News object to create.
     * @param reporter The authenticated User (MEMBER or ADMIN) who is creating the news.
     * @return The saved News object.
     */
    News createNews(News news, User reporter);

    /**
     * Search for news items by keyword (in topic, short detail, or reporter's name).
     * @param keyword The search term.
     * @param pageable Paging information.
     * @return A page of matching News.
     */
    Page<News> searchNews(String keyword, Pageable pageable);

    // We will add methods for deleting/updating news later for the ADMIN role
}
