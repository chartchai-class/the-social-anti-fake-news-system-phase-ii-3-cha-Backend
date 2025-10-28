package se331.backend.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import se331.backend.entity.Comment;
import se331.backend.entity.CommentDTO;
import se331.backend.entity.CommentPostDTO;
import se331.backend.entity.News;
import se331.backend.security.user.User;
import se331.backend.security.user.Role;
import se331.backend.security.user.UserRepository;
import se331.backend.service.CommentService;
import se331.backend.service.NewsService;
import se331.backend.util.LabMapper;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/news") // Back to /api/v1/news
public class NewsController {
    final NewsService newsService;
    final UserRepository userRepository;
    final CommentService commentService;

    @GetMapping
    public ResponseEntity<?> getNewsList(
            @RequestParam(value = "limit", required = false) Integer perPage,
            @RequestParam(value = "_page", required = false) Integer page,
            @RequestParam(value = "topic", required = false) String keyword,
            @RequestParam(value = "status", required = false) String status
    ) {
        perPage = perPage == null ? 4 : perPage;
        page = page == null ? 1 : page;

        Page<News> pageOutput;

        if (keyword != null && status != null && !status.equalsIgnoreCase("ALL")) {
            pageOutput = newsService.searchNewsWithStatus(keyword, status, PageRequest.of(page - 1, perPage));

        } else if (keyword != null) {
            pageOutput = newsService.searchNews(keyword, PageRequest.of(page - 1, perPage));

        } else if (status != null && !status.equalsIgnoreCase("ALL")) {
            pageOutput = newsService.getNewsByStatus(status, PageRequest.of(page - 1, perPage));

        } else {
            pageOutput = newsService.getNewList(perPage, page);
        }

        HttpHeaders responseHeaders = new HttpHeaders();
        responseHeaders.set("x-total-count", String.valueOf(pageOutput.getTotalElements()));

        return new ResponseEntity<>(
                LabMapper.INSTANCE.getNewsDto(pageOutput.getContent()), responseHeaders, HttpStatus.OK
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getNewsById(@PathVariable Long id) {
        News output = newsService.getNews(id);
        if (output != null) {
            return ResponseEntity.ok(LabMapper.INSTANCE.getNewsDetailDTO(output));
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"The given id was not found");
        }
    }
    @PostMapping
    @PreAuthorize("hasAnyRole('MEMBER','ADMIN')")
    public ResponseEntity<?> addNews(@RequestBody News news, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Please log in before creating news.");
        }

        String email = authentication.getName();
        User reporter = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Authenticated user not found."));

        boolean allowed = reporter.getRoles().stream().anyMatch(role -> role == Role.MEMBER || role == Role.ADMIN);
        if (!allowed) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You do not have permission to add news.");
        }

        news.setId(null);
        news.setReporter(reporter);
        news.setIsDeleted(false);

        News output = newsService.createNews(news, reporter);
        return ResponseEntity.status(HttpStatus.CREATED).body(LabMapper.INSTANCE.getNewsDto(output));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteNews(@PathVariable Long id) {
        try {
            News deletedNews = newsService.deleteNews(id);
            return ResponseEntity.ok(LabMapper.INSTANCE.getNewsDto(deletedNews));
        } catch (ResponseStatusException e) {
            throw e;
        }
    }

    @GetMapping("/deleted")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getDeletedNewsList(
            @RequestParam(value = "limit", required = false) Integer perPage,
            @RequestParam(value = "_page", required = false) Integer page
    ) {
        perPage = perPage == null ? 4 : perPage;
        page = page == null ? 1 : page;

        Page<News> pageOutput = newsService.getDeletedNewsList(perPage, page);

        HttpHeaders responseHeaders = new HttpHeaders();
        responseHeaders.set("x-total-count", String.valueOf(pageOutput.getTotalElements()));

        return new ResponseEntity<>(
                LabMapper.INSTANCE.getNewsDto(pageOutput.getContent()), responseHeaders, HttpStatus.OK
        );
    }

    @PutMapping("/{id}/restore")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> restoreNews(@PathVariable Long id) {
        try {
            News restoredNews = newsService.restoreNews(id);
            if (restoredNews == null) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "News not found or already restored");
            }
            return ResponseEntity.ok(LabMapper.INSTANCE.getNewsDto(restoredNews));
        } catch (ResponseStatusException e) {
            throw e;
        }
    }
}

