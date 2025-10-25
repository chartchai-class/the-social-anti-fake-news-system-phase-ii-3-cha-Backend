package se331.backend.entity;

import lombok.Data;

@Data
public class CommentCreateRequestDTO {
    Long id;
    Long newsId;
    Long userId;
    String text;
    String imageUrl;
}
