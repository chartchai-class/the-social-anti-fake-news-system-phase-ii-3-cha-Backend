package se331.backend.entity;


import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Builder
public class CommentDTO {
    Long id;
    String user;
    String vote;
    String comment;
    String imageUrl;
    LocalDateTime createdAt;
}

