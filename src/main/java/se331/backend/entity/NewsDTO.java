package se331.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class NewsDTO {
    Long id;
    String topic;
    String shortDetail;
    String fullDetail;
    String imageNews;
    News.Status status;
    String reporter;
    LocalDateTime createdAt;
    List<CommentDTO> comments;

}
