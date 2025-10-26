package se331.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import se331.backend.entity.News;
import se331.backend.security.user.UserDTO;

import java.time.LocalDateTime;

/**
 * DTO for representing News in a list view.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NewsDTO {
    Long id;
    String topic;
    String shortDetail;
    String imageNews;
    News.Status status;
    UserDTO reporter; // Assuming UserDTO is in the user package
    LocalDateTime createdAt;
}
