package se331.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se331.backend.entity.News;

import java.util.List;

/**
 * Repository interface for News entity.
 * Spring Data JPA will automatically create the implementation.
 */
public interface NewsRepository extends JpaRepository<News, Long> {
    // We can add custom query methods here later for filtering and searching,
     List<News> findByStatus(News.Status status);
}
