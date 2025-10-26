package se331.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import se331.backend.entity.News;
import se331.backend.entity.NewsRepository;
import se331.backend.security.user.User;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class NewsServiceImpl implements NewsService {

    private final NewsRepository newsRepository;

    @Override
    public Page<News> getAllNews(Pageable pageable) {
        // Only return news items that are not deleted
        return newsRepository.findByIsDeleted(false, pageable);
    }

    @Override
    public News getNewsById(Long id) {
        // Find news by ID and ensure it's not marked as deleted
        return newsRepository.findByIdAndIsDeleted(id, false).orElse(null);
    }

    @Override
    @Transactional
    public News createNews(News news, User reporter) {
        // Set necessary metadata before saving
        news.setReporter(reporter);
        news.setIsDeleted(false);
        news.setCreatedAt(LocalDateTime.now());

        return newsRepository.save(news);
    }

    @Override
    public Page<News> searchNews(String keyword, Pageable pageable) {
        // The search logic calls the complex query defined in the NewsRepository.
        // It searches for the keyword across four fields, ensuring the item is not deleted (false).
        return newsRepository.findByTopicContainingIgnoreCaseOrShortDetailContainingIgnoreCaseOrReporterFirstnameContainingIgnoreCaseOrReporterLastnameContainingIgnoreCaseAndIsDeleted(
                keyword,
                keyword,
                keyword,
                keyword,
                false,
                pageable
        );
    }
}
