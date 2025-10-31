package se331.backend.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import se331.backend.entity.News;

import java.util.List;
import java.util.Optional;

public interface NewsRepository extends JpaRepository<News,Long> {

    List<News> findAll();

    long countByIsDeletedFalse();

    Page<News> findAllByIsDeletedFalse(Pageable pageRequest);

    Optional<News> findByIdAndIsDeletedFalse(Long id);

    Page<News> findByStatusAndIsDeletedFalse(News.Status status, Pageable pageable);

    @Query("""
        SELECT n FROM News n
        LEFT JOIN n.reporter reporter
        WHERE n.isDeleted = false AND (
            LOWER(COALESCE(n.topic, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
            LOWER(COALESCE(n.shortDetail, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
            LOWER(COALESCE(reporter.firstname, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
            LOWER(COALESCE(reporter.lastname, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
            LOWER(CONCAT(COALESCE(reporter.firstname, ''), ' ', COALESCE(reporter.lastname, ''))) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
            LOWER(COALESCE(CAST(n.status AS string), '')) LIKE LOWER(CONCAT('%', :keyword, '%'))
        )
    """)
    Page<News> searchNews(@Param("keyword") String keyword, Pageable pageable);

    @Query("""
        SELECT n FROM News n
        LEFT JOIN n.reporter reporter
        WHERE n.isDeleted = false
          AND n.status = :status
          AND (
            LOWER(COALESCE(n.topic, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
            LOWER(COALESCE(n.shortDetail, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
            LOWER(COALESCE(reporter.firstname, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
            LOWER(COALESCE(reporter.lastname, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
            LOWER(CONCAT(COALESCE(reporter.firstname, ''), ' ', COALESCE(reporter.lastname, ''))) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
            LOWER(COALESCE(CAST(n.status AS string), '')) LIKE LOWER(CONCAT('%', :keyword, '%'))
          )
    """)
    Page<News> searchNewsByStatus(@Param("keyword") String keyword,
                                  @Param("status") News.Status status,
                                  Pageable pageable);
    Page<News> findAllByIsDeletedTrue(Pageable pageable);

    Optional<News> findByIdAndIsDeletedTrue(Long id);

}
