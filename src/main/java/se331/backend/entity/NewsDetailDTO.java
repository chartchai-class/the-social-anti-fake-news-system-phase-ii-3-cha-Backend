package se331.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import se331.backend.entity.News;
import se331.backend.security.user.UserDTO;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NewsDetailDTO {
    Long id;
    String topic;
    String shortDetail;
    String fullDetail;
    String imageNews;
    News.Status status;
    UserDTO reporter;
    LocalDateTime createdAt;

    Long votesFake;
    Long votesNotFake;

    List<CommentDTO> comments;

}
