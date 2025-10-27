package se331.backend.entity;

import lombok.Data;

import java.util.List;

@Data
public class CommentPostDTO {
    Comment.VoteType vote;
    String comment;
    List<String> imageUrl;
}
