package se331.backend.security.auth;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import se331.backend.security.user.Role;

import java.util.List;

/**
 * A DTO for returning user information upon successful authentication or registration.
 * This includes sensitive info like email and roles, which we don't want in a public DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserAuthDTO {
    private Integer id;
    private String firstname;
    private String lastname;
    private String email;
    private String profileImageUrl;
    private List<Role> roles;
}
