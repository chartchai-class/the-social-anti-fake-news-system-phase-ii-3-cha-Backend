package se331.backend.security.auth;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for returning a JWT token and user info on successful login/register.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AuthenticationResponse {

    @JsonProperty("access_token")
    private String accessToken;

    // Return the UserAuthDTO (which has roles) upon successful login
    private UserAuthDTO user;

    // Used for messages (e.g., registration success, errors)
    private String message;
}
