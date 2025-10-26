package se331.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import se331.backend.entity.News;
import se331.backend.security.user.UserDTO;

import java.time.LocalDateTime;

/**
 * A DTO for representing News in a list view.
 * It includes a simplified UserDTO for the reporter.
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
    UserDTO reporter; // Use the UserDTO we created earlier
    LocalDateTime createdAt;
}
