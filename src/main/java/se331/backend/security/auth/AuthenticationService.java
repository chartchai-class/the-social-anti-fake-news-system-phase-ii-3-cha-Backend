package se331.backend.security.auth;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import se331.backend.security.config.JwtService;
import se331.backend.security.user.Role;
import se331.backend.security.user.User;
import se331.backend.security.user.UserRepository;
import se331.backend.util.LabMapper;

/**
 * Service class that handles the core logic for user registration and authentication.
 * It coordinates interaction between the UserRepository, PasswordEncoder, and JwtService.
 */
@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final LabMapper labMapper; // Injected via @RequiredArgsConstructor

    /**
     * Registers a new user in the system.
     * New users are assigned the 'READER' role (per project requirement).
     */
    @Transactional
    public AuthenticationResponse register(RegisterRequest request) {
        // 1. Check if user already exists
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            return AuthenticationResponse.builder()
                    .message("Error: Email is already registered!")
                    .build();
        }

        // 2. Create and save the new User entity
        User user = User.builder()
                .firstname(request.getFirstname())
                .lastname(request.getLastname())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword())) // HASH PASSWORD
                .profileImageUrl(request.getProfileImageUrl())
                .enabled(true)
                .build();

        // 3. Assign the default role
        user.getRoles().add(Role.READER);

        userRepository.save(user);

        return AuthenticationResponse.builder()
                .message("User registration successful. Please log in.")
                .build();
    }

    /**
     * Authenticates an existing user and issues a JWT.
     */
    public AuthenticationResponse authenticate(AuthenticationRequest request) {
        // 1. Authenticate credentials (throws AuthenticationException if invalid)
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(), // Username is the email
                        request.getPassword()
                )
        );

        // 2. Fetch the user (guaranteed to succeed if authentication passed)
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found after authentication."));

        // 3. Generate the JWT token
        String jwtToken = jwtService.generateToken(user);

        // 4. Map the User entity to the DTO for client response
        UserAuthDTO userAuthDTO = labMapper.toUserAuthDTO(user);

        // 5. Return the token and user data
        return AuthenticationResponse.builder()
                .accessToken(jwtToken)
                .user(userAuthDTO)
                .message("Authentication successful.")
                .build();
    }
}
