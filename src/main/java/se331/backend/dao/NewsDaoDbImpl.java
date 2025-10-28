package se331.backend.dao;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import se331.backend.entity.News;
import se331.backend.repository.NewsRepository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
@Profile("db")
public class NewsDaoDbImpl implements NewsDao{
    final NewsRepository newsRepository;

    @Override
    public Integer getNewsSize() {
        return Math.toIntExact(newsRepository.countByIsDeletedFalse());
    }

    @Override
    public Page<News> getNewsList(Integer pageSize, Integer page){
        pageSize = (pageSize == null) ? 10 : pageSize;
        page = (page == null) ? 1 : page;
        return newsRepository.findAllByIsDeletedFalse(PageRequest.of(page-1, pageSize));
    }

    @Override
    public News getNews(Long id) {
        return newsRepository.findByIdAndIsDeletedFalse(id).orElse(null);
    }

    @Override
    public News save(News news) {
        return newsRepository.save(news);
    }

    @Override
    public Page<News> searchNews(String keyword, Pageable pageable) {
        return newsRepository.findByIsDeletedFalseAndTopicIgnoreCaseContainingOrIsDeletedFalseAndShortDetailIgnoreCaseContainingOrIsDeletedFalseAndReporter_FirstnameIgnoreCaseContainingOrIsDeletedFalseAndReporter_LastnameIgnoreCaseContaining(
                keyword, keyword, keyword, keyword, pageable
        );
    }

    @Override
    public void delete(Long id) {
    }

    @Override
    public Page<News> getNewsByStatus(News.Status status, Pageable pageable) {
        return newsRepository.findByStatusAndIsDeletedFalse(status, pageable);
    }

    @Override
    public Page<News> searchNewsWithStatus(String keyword, News.Status status, Pageable pageable) {
        return newsRepository.findByStatusAndIsDeletedFalseAndTopicIgnoreCaseContainingOrStatusAndIsDeletedFalseAndShortDetailIgnoreCaseContainingOrStatusAndIsDeletedFalseAndReporter_FirstnameIgnoreCaseContainingOrStatusAndIsDeletedFalseAndReporter_LastnameIgnoreCaseContaining(status, keyword, status, keyword, status, keyword, status, keyword, pageable);
    }

    @Override
    public Page<News> getDeletedNewsList(Integer pageSize, Integer page) {
        pageSize = (pageSize == null) ? 10 : pageSize;
        page = (page == null) ? 1 : page;
        return newsRepository.findAllByIsDeletedTrue(PageRequest.of(page-1, pageSize));
    }

    @Override
    public News getDeletedNews(Long id) {
        return newsRepository.findByIdAndIsDeletedTrue(id).orElse(null);
    }
    @Override
    public News findByIdEvenIfDeleted(Long id) {
        Optional<News> newsOptional = newsRepository.findById(id);
        return newsOptional.orElse(null);
    }
}

