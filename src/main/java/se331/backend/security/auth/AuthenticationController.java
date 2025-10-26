package se331.backend.security.auth;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid; // Import for basic validation

/**
 * REST Controller for user authentication and registration endpoints.
 * Base path: /api/v1/auth
 */
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    /**
     * Endpoint for new user registration.
     * @param request DTO containing user registration details.
     * @return ResponseEntity with a success message.
     */
    @PostMapping("/register")
    public ResponseEntity<AuthenticationResponse> register(
            @Valid @RequestBody RegisterRequest request // Basic validation added
    ) {
        // The service handles creation and returns a success message
        return ResponseEntity.ok(authenticationService.register(request));
    }

    /**
     * Endpoint for user login/authentication.
     * @param request DTO containing user credentials.
     * @return ResponseEntity with JWT (access_token) and UserAuthDTO.
     */
    @PostMapping("/authenticate")
    public ResponseEntity<AuthenticationResponse> authenticate(
            @Valid @RequestBody AuthenticationRequest request // Basic validation added
    ) {
        // The service handles authentication and returns the token + user data
        return ResponseEntity.ok(authenticationService.authenticate(request));
    }
}
