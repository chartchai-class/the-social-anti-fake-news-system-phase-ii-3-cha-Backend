package se331.backend.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import se331.backend.entity.Comment;
import se331.backend.entity.CommentDTO;
import se331.backend.entity.CommentPostDTO;
import se331.backend.entity.News;
import se331.backend.security.user.User;
import se331.backend.security.user.UserRepository;
import se331.backend.service.CommentService;
import se331.backend.service.NewsService;
import se331.backend.util.LabMapper;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
public class NewsController {
    final NewsService newsService;
    final UserRepository userRepository;
    final CommentService commentService;

    @GetMapping("news")
    public ResponseEntity<?> getNewsList(
            @RequestParam(value = "limit", required = false) Integer perPage,
            @RequestParam(value = "_page", required = false) Integer page,
            @RequestParam(value = "topic", required = false) String topic,
            @RequestParam(value = "shortDetail", required = false) String shortDetail,
            @RequestParam(value = "status", required = false) String status
    ) {

        perPage = perPage == null ? 4 : perPage;
        page = page == null ? 1 : page;

        Page<News> pageOutput;

        if (topic != null && status != null && !status.equalsIgnoreCase("ALL")) {
            pageOutput = newsService.searchNewsWithStatus(topic, status, PageRequest.of(page-1, perPage));

        } else if (topic != null) {
            pageOutput = newsService.searchNews(topic, PageRequest.of(page-1, perPage));
        } else if (status != null && !status.equalsIgnoreCase("ALL")) {
            pageOutput = newsService.getNewsByStatus(status, PageRequest.of(page-1, perPage));
        } else if (shortDetail != null) {
            pageOutput = newsService.searchNews(shortDetail, PageRequest.of(page-1, perPage));
        } else {
            pageOutput = newsService.getNewList(perPage, page);
        }

        HttpHeaders responseHeaders = new HttpHeaders();
        responseHeaders.set("x-total-count", String.valueOf(pageOutput.getTotalElements()));

        return new ResponseEntity<>(
                LabMapper.INSTANCE.getNewsDto(pageOutput.getContent()), responseHeaders, HttpStatus.OK
        );
    }

    @GetMapping("news/{id}")
    public ResponseEntity<?> getNewsById(@PathVariable Long id) {
        News output = newsService.getNews(id);
        if (output != null) {
            return ResponseEntity.ok(LabMapper.INSTANCE.getNewsDetailDTO(output));
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"The given id was not found");
        }
    }

    @PostMapping("/news")
    public ResponseEntity<?> addNews(@RequestBody News news) {
        News output = newsService.save(news);
        return ResponseEntity.ok(LabMapper.INSTANCE.getNewsDto(output));
    }

    @DeleteMapping("/news/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteNews(@PathVariable Long id) {
        News news = newsService.getNews(id);
        if (news == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "News not found");
        }
        newsService.deleteNews(id);
        return ResponseEntity.noContent().build();
    }

}

