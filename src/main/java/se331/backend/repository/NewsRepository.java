package se331.backend.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import se331.backend.entity.News;

import java.util.List;
import java.util.Optional;

public interface NewsRepository extends JpaRepository<News,Long> {

    List<News> findAll();

    long countByIsDeletedFalse();

    Page<News> findAllByIsDeletedFalse(Pageable pageRequest);

    Optional<News> findByIdAndIsDeletedFalse(Long id);

    Page<News> findByStatusAndIsDeletedFalse(News.Status status, Pageable pageable);

    Page<News> findByIsDeletedFalseAndTopicIgnoreCaseContainingOrIsDeletedFalseAndShortDetailIgnoreCaseContainingOrIsDeletedFalseAndReporter_FirstnameIgnoreCaseContainingOrIsDeletedFalseAndReporter_LastnameIgnoreCaseContaining(
            String topic,
            String shortDetail,
            String reporterFirstname,
            String reporterLastname,
            Pageable pageRequest
    );

    Page<News> findByStatusAndIsDeletedFalseAndTopicIgnoreCaseContainingOrStatusAndIsDeletedFalseAndShortDetailIgnoreCaseContainingOrStatusAndIsDeletedFalseAndReporter_FirstnameIgnoreCaseContainingOrStatusAndIsDeletedFalseAndReporter_LastnameIgnoreCaseContaining(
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
    Page<News> findAllByIsDeletedTrue(Pageable pageable);

    Optional<News> findByIdAndIsDeletedTrue(Long id);

}
