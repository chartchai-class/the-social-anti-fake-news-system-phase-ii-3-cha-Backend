package se331.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import se331.backend.entity.News;
import se331.backend.security.user.UserDTO;

import java.time.LocalDateTime;

/**
 * A DTO for the detailed view of a News item.
 * Includes all fields from the list view plus the fullDetail.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NewsDetailDTO {
    Long id;
    String topic;
    String shortDetail;
    String fullDetail; // The main extra field
    String imageNews;
    News.Status status;
    UserDTO reporter; // Use the UserDTO
    LocalDateTime createdAt;

    // We will add lists of comments/votes here later
}
