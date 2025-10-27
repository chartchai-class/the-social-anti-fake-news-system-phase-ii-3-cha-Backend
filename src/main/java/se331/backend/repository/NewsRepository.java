package se331.backend.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import se331.backend.entity.News;

import java.util.Optional;

public interface NewsRepository extends JpaRepository<News,Long> {

    Page<News> findByIsDeleted(Boolean isDeleted, Pageable pageable);

    Optional<News> findByIdAndIsDeleted(Long id, Boolean isDeleted);

    Page<News> findByTopicContainingIgnoreCaseOrShortDetailContainingIgnoreCaseOrReporterFirstnameContainingIgnoreCaseOrReporterLastnameContainingIgnoreCaseAndIsDeleted(
            String topicKeyword,
            String detailKeyword,
            String reporterFirstNameKeyword,
            String reporterLastNameKeyword,
            Boolean isDeleted,
            Pageable pageable
    );
}

