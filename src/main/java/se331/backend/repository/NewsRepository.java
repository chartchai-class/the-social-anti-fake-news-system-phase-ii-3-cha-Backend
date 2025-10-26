package se331.backend.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import se331.backend.entity.News;

import java.util.Optional;
import java.util.List;

/**
 * Repository interface for News entity.
 * Spring Data JPA will automatically create the implementation.
 */
public interface NewsRepository extends JpaRepository<News, Long> {

    /**
     * Finds all news items that are not marked as deleted.
     */
    Page<News> findByIsDeleted(Boolean isDeleted, Pageable pageable);

    /**
     * Finds a single news item by its ID that is not marked as deleted.
     */
    Optional<News> findByIdAndIsDeleted(Long id, Boolean isDeleted);

    /**
     * Searches for news items (not deleted) based on a keyword.
     * The keyword is matched against the topic, short detail, or the reporter's firstname or lastname.
     * This method is inspired by your friend's code but adapted for our User entity.
     */
    Page<News> findByTopicContainingIgnoreCaseOrShortDetailContainingIgnoreCaseOrReporterFirstnameContainingIgnoreCaseOrReporterLastnameContainingIgnoreCaseAndIsDeleted(
            String topicKeyword,
            String detailKeyword,
            String reporterFirstNameKeyword,
            String reporterLastNameKeyword,
            Boolean isDeleted,
            Pageable pageable
    );
}

