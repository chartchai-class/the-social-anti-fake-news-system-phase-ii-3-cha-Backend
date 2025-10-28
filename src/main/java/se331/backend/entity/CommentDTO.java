package se331.backend.entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CommentDTO {
    Long id;
    String voterName;
    String voterProfileImage;
    Comment.VoteType vote;
    String comment;
    LocalDateTime createdAt;
    Long newsId;
    List<String> imageUrl;
}

