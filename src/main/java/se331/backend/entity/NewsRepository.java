package se331.backend.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import se331.backend.entity.News;

import java.util.List;

public interface NewsRepository extends JpaRepository<News,Long> {
    List<News> findAll();
    Page<News> findByTopicIgnoreCaseContainingOrShortDetailIgnoreCaseContainingOrReporterIgnoreCaseContaining(String topic, String shortDetail, String reporter, Pageable pageRequest);
}

