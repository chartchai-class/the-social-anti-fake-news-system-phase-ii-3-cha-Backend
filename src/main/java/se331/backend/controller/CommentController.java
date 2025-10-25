package se331.backend.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import se331.backend.entity.Comment;
import se331.backend.entity.CommentDTO;
import se331.backend.service.CommentService;
import se331.backend.util.LapMapper;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/comments")
public class CommentController {
    final CommentService commentService;
    final LapMapper mapper;

    @GetMapping("/{newsId}")
    public List<CommentDTO> getComments(@PathVariable Long newsId) {
        return mapper.getCommentDTO(commentService.getCommentsByNewsId(newsId));
    }

    @PostMapping("/{newsId}")
    public CommentDTO addComment(@PathVariable Long newsId, @RequestBody Comment comment) {
        comment.setCreatedAt(LocalDateTime.now());
        // ต้องผูก news กับ user ก่อน save
        return mapper.getCommentDTO(commentService.save(comment));
    }

    @DeleteMapping("/{id}")
    public void deleteComment(@PathVariable Long id) {
        commentService.delete(id);
    }
}
