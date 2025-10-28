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

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/news")
public class CommentController {
    final CommentService commentService;
    final NewsService newsService;
    final UserRepository userRepository;


    @GetMapping("/{newsId}/comments")
    public ResponseEntity<?> getCommentsByNewsId(
            @PathVariable long newsId,
            @RequestParam(value = "limit", required = false) Integer perPage,
            @RequestParam(value = "_page", required = false) Integer page
    ) {
        perPage = perPage == null ? 3 : perPage;
        page = page == null ? 1 : page;

        Page<Comment> commentPage =
                commentService.getComment(newsId, PageRequest.of(page - 1, perPage));

        HttpHeaders responseHeaders = new HttpHeaders();
        responseHeaders.set("x-total-count", String.valueOf(commentPage.getTotalElements()));

        return new ResponseEntity<>(LabMapper.INSTANCE.getCommentDTO(commentPage.getContent()), responseHeaders, HttpStatus.OK
        );
    }

    @GetMapping("/comments")
    public ResponseEntity<List<CommentDTO>> getAllComments() {
        return ResponseEntity.ok(LabMapper.INSTANCE.getCommentDTO(commentService.getAllComments()));
    }

    @PostMapping("/{newsId}/votes")
    public ResponseEntity<CommentDTO> voteAndComment(@PathVariable Long newsId,
                                                     @RequestBody CommentPostDTO dto) {

        News news = newsService.getNews(newsId);
        if (news == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "News not found");
        }

        Comment comment = LabMapper.INSTANCE.toCommentEntity(dto);
        comment.setNews(news);

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User user = userRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Unauthorized"));
        comment.setVoter(user);

        Comment saved = commentService.save(comment);
        return ResponseEntity.ok(LabMapper.INSTANCE.getCommentDTO(saved));
    }


    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/comments/{id}")
    public ResponseEntity<Void> deleteComment(@PathVariable Long id) {
        commentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}