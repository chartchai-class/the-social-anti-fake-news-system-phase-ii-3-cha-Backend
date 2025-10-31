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
import se331.backend.entity.*;
import se331.backend.repository.CommentRepository;
import se331.backend.security.user.User;
import se331.backend.security.user.UserRepository;
import se331.backend.service.CommentService;
import se331.backend.service.NewsService;
import se331.backend.util.LabMapper;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/news")
public class CommentController {
    final CommentService commentService;
    final NewsService newsService;
    final UserRepository userRepository;
    final CommentRepository commentRepository;

    @GetMapping("/{newsId}/comments")
    public ResponseEntity<?> getCommentsByNewsId(
            @PathVariable long newsId,
            @RequestParam(value = "limit", required = false) Integer perPage,
            @RequestParam(value = "_page", required = false) Integer page
    ) {
        perPage = (perPage == null) ? 3 : perPage;
        page = (page == null) ? 1 : page;

        News news = newsService.getNews(newsId);
        if(news == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "News not found");
        }
        Page<Comment> commentPage =
                commentService.getCommentsByNews(news, PageRequest.of(page - 1, perPage), false);

        HttpHeaders headers = new HttpHeaders();
        headers.set("x-total-count", String.valueOf(commentPage.getTotalElements()));

        return new ResponseEntity<>(
                LabMapper.INSTANCE.getCommentDTO(commentPage.getContent()),
                headers,
                HttpStatus.OK
        );
    }

    @GetMapping("/comments")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<CommentDTO>> getAllCommentsForAdmin() {
        return ResponseEntity.ok(LabMapper.INSTANCE.getCommentDTO(commentService.getAllComments(true)));
    }

    @PostMapping("/{newsId}/votes")
    public ResponseEntity<?> voteAndComment(@PathVariable Long newsId,
                                                     @RequestBody CommentPostDTO dto) {

        News news = newsService.getNews(newsId);
        if (news == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "News not found");
        }

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User user = userRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Unauthorized"));

        if (commentRepository.existsByVoterAndNews(user, news)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("You already voted for this news.");
        }
        Comment comment = LabMapper.INSTANCE.toCommentEntity(dto);
        comment.setNews(news);
        comment.setVoter(user);

        Comment saved = commentService.saveComment(comment);
        return ResponseEntity.ok(LabMapper.INSTANCE.getCommentDTO(saved));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{newsId}/comments/{id}")
    public ResponseEntity<Void> deleteComment(@PathVariable Long newsId,
                                              @PathVariable Long id) {
        News news = newsService.getNews(newsId);
        if (news == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "News not found");
        }

        Optional<Comment> commentOpt = commentService.getComment(id);
        if (commentOpt.isEmpty() || !commentOpt.get().getNews().getId().equals(newsId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Comment not found in this news");
        }

        commentService.deleteComment(id);
        return ResponseEntity.noContent().build();
    }
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/comments/deleted")
    public ResponseEntity<?> getDeletedComments(
            @RequestParam(value = "newsId", required = false) Long newsId,
            @RequestParam(value = "limit", required = false) Integer perPage,
            @RequestParam(value = "_page", required = false) Integer page
    ) {
        perPage = (perPage == null) ? 10 : perPage;
        page = (page == null) ? 1 : page;

        Page<Comment> deletedPage;
        if (newsId != null) {
            deletedPage = commentService.getDeletedCommentsByNews(newsId, PageRequest.of(page - 1, perPage));
        } else {
            deletedPage = commentService.getDeletedComments(PageRequest.of(page - 1, perPage));
        }

        HttpHeaders headers = new HttpHeaders();
        headers.set("x-total-count", String.valueOf(deletedPage.getTotalElements()));

        return new ResponseEntity<>(
                LabMapper.INSTANCE.getCommentDTO(deletedPage.getContent()),
                headers,
                HttpStatus.OK
        );
    }
}
