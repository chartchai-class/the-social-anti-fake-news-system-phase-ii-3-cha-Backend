package se331.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import se331.backend.entity.News;
import se331.backend.repository.NewsRepository;
import se331.backend.security.user.User;
import se331.backend.security.user.UserRepository; // Import UserRepository

@Service
@RequiredArgsConstructor
public class NewsServiceImpl implements NewsService {

    // We inject the JPA repositories directly
    private final NewsRepository newsRepository;
    private final UserRepository userRepository; // Needed to handle reporter info if needed

    @Override
    public Page<News> getAllNews(Pageable pageable) {
        // Find all non-deleted news
        return newsRepository.findByIsDeleted(false, pageable);
    }

    @Override
    public News getNewsById(Long id) {
        // Find non-deleted news by ID
        return newsRepository.findByIdAndIsDeleted(id, false).orElse(null);
    }

    @Override
    @Transactional
    public News createNews(News news, User reporter) {
        // Ensure the reporter is attached to the entity
        news.setReporter(reporter);
        news.setIsDeleted(false); // Ensure it's not deleted by default
        // The @CreatedDate annotation on News.java will handle createdAt
        return newsRepository.save(news);
    }

    @Override
    public Page<News> searchNews(String keyword, Pageable pageable) {
        // We need to add the custom search method to our NewsRepository
        // This is inspired by your friend's code but adapted for our User entity
        return newsRepository.findByTopicContainingIgnoreCaseOrShortDetailContainingIgnoreCaseOrReporterFirstnameContainingIgnoreCaseOrReporterLastnameContainingIgnoreCaseAndIsDeleted(
                keyword, keyword, keyword, keyword, false, pageable
        );
    }
}
