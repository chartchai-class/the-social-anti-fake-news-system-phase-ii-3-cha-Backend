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

@Repository
@RequiredArgsConstructor
@Profile("db") // This means this file will only be used if the "db" profile is active
public class NewsDaoDbImpl implements NewsDao{
    final NewsRepository newsRepository;

    @Override
    public Integer getNewsSize() {
        return Math.toIntExact(newsRepository.count());
    }

    @Override
    public Page<News> getNewsList(Integer pageSize, Integer page){
        pageSize = (pageSize == null) ? 10 : pageSize;
        page = (page == null) ? 1 : page;

        // FIX: Call the correct repository method that includes the 'isDeleted' flag
        return newsRepository.findByIsDeleted(false, PageRequest.of(page-1, pageSize));
    }

    @Override
    public News getNews(Long id) {
        return newsRepository.findByIdAndIsDeleted(id, false).orElse(null);
    }

    @Override
    public News save(News news) {
        return newsRepository.save(news);
    }

    @Override
    public Page<News> searchNews(String keyword, Pageable pageable) {
        return newsRepository.findByTopicContainingIgnoreCaseOrShortDetailContainingIgnoreCaseOrReporterFirstnameContainingIgnoreCaseOrReporterLastnameContainingIgnoreCaseAndIsDeleted(
                keyword, keyword, keyword, keyword, false, pageable
        );
    }
    @Override
    public void delete(Long id) {
        News news = this.getNews(id);
        if (news != null) {
            news.setIsDeleted(true);
            newsRepository.save(news);
        }
    }
}
