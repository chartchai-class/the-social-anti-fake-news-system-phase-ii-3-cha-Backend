package se331.backend.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CommentResponseDTO {
    private Long id;
    private Long newsId;
    private Long userId;
    private String user;
    private String vote;
    private String comment;
    private String imageUrl;
    private LocalDateTime createdAt;
}
