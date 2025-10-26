package se331.backend.entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CommentDTO {
    Long id;
    String name;
    Comment.VoteType vote;
    String comment;
    String imageUrl;
    LocalDateTime createdAt;
    Long newsId;
}

