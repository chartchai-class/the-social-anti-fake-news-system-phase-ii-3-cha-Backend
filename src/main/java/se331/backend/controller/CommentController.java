package se331.backend.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import se331.backend.entity.Comment;
import se331.backend.entity.CommentDTO;
import se331.backend.entity.News;
import se331.backend.service.CommentService;
import se331.backend.service.NewsService;
import se331.backend.util.LapMapper;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class CommentController {
    final CommentService commentService;
    final NewsService newsService;

    // -------- GET comments by newsId with pagination --------
    @GetMapping("/comments/news/{newsId}")
    public ResponseEntity<?> getCommentsByNewsId(@PathVariable long newsId,
                                                 @RequestParam(value = "page",defaultValue = "1")Integer page,
                                                 @RequestParam(value = "pageSize",defaultValue = "5")Integer pageSize) {
        Page<Comment> commentPage = commentService.getComment(newsId, PageRequest.of(page-1, pageSize));
        return ResponseEntity.ok(LapMapper.INSTANCE.getCommentDTO(commentPage.getContent()));
    }

    @GetMapping("/comments")
    public ResponseEntity<List<CommentDTO>> getAllComments() {
        return ResponseEntity.ok(LapMapper.INSTANCE.getCommentDTO(commentService.getAllComments()));
    }

    @PostMapping("/comments/news/{newsId}")
    public ResponseEntity<CommentDTO> addComment(@PathVariable Long newsId, @RequestBody Comment comment) {
        News news = newsService.getNews(newsId);
        if (news == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"News not found");
        }

        comment.setNews(news);
        return ResponseEntity.ok(
                LapMapper.INSTANCE.getCommentDTO(commentService.save(comment))
        );
    }


    @DeleteMapping("/comments/{id}")
    public ResponseEntity<Void> deleteComment(@PathVariable Long id) {
        commentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}