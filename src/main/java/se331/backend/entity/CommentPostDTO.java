package se331.backend.entity;

import lombok.Data;

@Data
public class CommentPostDTO {
    Comment.VoteType vote;
    String comment;
    String imageUrl;
}
