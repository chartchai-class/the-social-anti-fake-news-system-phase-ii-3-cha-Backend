package se331.backend.security.auth;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import se331.backend.security.user.Role;

import java.util.List;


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
