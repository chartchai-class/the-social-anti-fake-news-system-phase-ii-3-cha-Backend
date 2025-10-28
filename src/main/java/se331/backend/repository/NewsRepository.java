package se331.backend.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import se331.backend.entity.News;

import java.util.List;

public interface NewsRepository extends JpaRepository<News,Long> {
    List<News> findAll();
    Page<News> findByTopicIgnoreCaseContainingOrShortDetailIgnoreCaseContainingOrReporter_FirstnameIgnoreCaseContainingOrReporter_LastnameIgnoreCaseContaining(
            String topic,
            String shortDetail,
            String reporterFirstname,
            String reporterLastname,
            Pageable pageRequest
    );
    Page<News> findByStatus(News.Status status, Pageable pageable);

    Page<News> findByStatusAndTopicIgnoreCaseContaining(News.Status status, String topic, Pageable pageable);
    Page<News> findByStatusAndTopicIgnoreCaseContainingOrStatusAndShortDetailIgnoreCaseContainingOrStatusAndReporter_FirstnameIgnoreCaseContainingOrStatusAndReporter_LastnameIgnoreCaseContaining(
            News.Status status,
            String topic,
            News.Status status2,
            String shortDetail,
            News.Status status3,
            String reporterFirstname,
            News.Status status4,
            String reporterLastname,
            Pageable pageable
    );
}

