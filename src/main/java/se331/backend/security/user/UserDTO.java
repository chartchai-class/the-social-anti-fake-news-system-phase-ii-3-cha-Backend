package se331.backend.security.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import se331.backend.security.user.Role;

import java.util.List;

/**
 * A simplified DTO for representing a User,
 * often used when embedding user info in other objects (like a news reporter).
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Integer id;
    private String firstname;
    private String lastname;
    private String profileImageUrl;
}
