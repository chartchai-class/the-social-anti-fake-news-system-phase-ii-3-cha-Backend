package se331.backend.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import se331.backend.entity.News;
import se331.backend.security.user.User;
import se331.backend.service.NewsService;
import se331.backend.util.LabMapper; // Import our Spring-managed mapper

@RestController
@RequestMapping("/api/v1/news") // Standardized API path
@RequiredArgsConstructor
public class NewsController {

    private final NewsService newsService;
    private final LabMapper labMapper; // Inject our Spring-managed mapper

    @GetMapping
    public ResponseEntity<?> getNewsList(
            // Use standard Spring 'page' (0-indexed) and 'size'
            @RequestParam(value = "page", defaultValue = "0") Integer page,
            @RequestParam(value = "size", defaultValue = "10") Integer size,
            @RequestParam(value = "keyword", required = false) String keyword
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<News> newsPage;

        if (keyword != null && !keyword.isEmpty()) {
            newsPage = newsService.searchNews(keyword, pageable);
        } else {
            newsPage = newsService.getAllNews(pageable);
        }

        HttpHeaders responseHeaders = new HttpHeaders();
        responseHeaders.set("x-total-count", String.valueOf(newsPage.getTotalElements()));

        // TODO: We need to create a NewsDTO and map the page content
        // For now, returning the entity, but we will fix this.
        return new ResponseEntity<>(newsPage.getContent(), responseHeaders, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getNewsById(@PathVariable("id") Long id) {
        News news = newsService.getNewsById(id);
        if (news == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "News item not found");
        }
        // TODO: Map this to a NewsDTO
        return ResponseEntity.ok(news);
    }

    @PostMapping
    // @PreAuthorize("hasAnyRole('MEMBER', 'ADMIN')") // We can add this later
    public ResponseEntity<?> createNews(@RequestBody News news, Authentication authentication) {
        // Get the authenticated user principal
        User reporter = (User) authentication.getPrincipal();

        News createdNews = newsService.createNews(news, reporter);

        // TODO: Map this to a NewsDTO
        return new ResponseEntity<>(createdNews, HttpStatus.CREATED);
    }
}
