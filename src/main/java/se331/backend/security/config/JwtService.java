package se331.backend.security.config;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.function.Function;

/**
 * Service responsible for all JWT-related operations using the com.auth0.jwt library.
 * - Generating tokens
 * - Extracting claims
 * - Validating tokens
 */
@Service
public class JwtService {

    private static final Logger logger = LoggerFactory.getLogger(JwtService.class);

    @Value("${application.security.jwt.secret-key}")
    private String secretKey;

    @Value("${application.security.jwt.expiration}")
    private long jwtExpiration;
    // @Value("${application.security.jwt.refresh-token.expiration}")
    // private long refreshExpiration;

    private Algorithm algorithm;
    private JWTVerifier verifier;

    /**
     * This method is called after the service is constructed and properties are injected.
     * It initializes the reusable Algorithm and Verifier instances based on the secret key.
     */
    @PostConstruct
    private void init() {
        try {
            // Use HMAC256 for the signing algorithm
            this.algorithm = Algorithm.HMAC256(secretKey.getBytes());
            // Build a verifier that uses the same algorithm
            this.verifier = JWT.require(algorithm).build();
        } catch (IllegalArgumentException e) {
            logger.error("Error initializing JwtService: secretKey is not valid for HMAC256.", e);
            // Handle the case where the key is invalid (e.g., too short)
            // This will cause the application to fail to start, which is good practice.
            throw new RuntimeException("Invalid JWT secret key.", e);
        }
    }

    /**
     * Extracts the username (subject) from the JWT token.
     * @param token The JWT token string.
     * @return The username (subject), or null if verification fails.
     */
    public String extractUsername(String token) {
        try {
            DecodedJWT decodedJWT = verifier.verify(token);
            return decodedJWT.getSubject();
        } catch (JWTVerificationException e) {
            logger.warn("Cannot extract username from token: {}", e.getMessage());
            return null;
        }
    }

    /**
     * Extracts a specific claim from the JWT token.
     * Note: For custom claims, you'd use decodedJWT.getClaim("claimName").asString(), etc.
     */
    public <T> T extractClaim(String token, Function<DecodedJWT, T> claimsResolver) {
        try {
            final DecodedJWT decodedJWT = verifier.verify(token);
            return claimsResolver.apply(decodedJWT);
        } catch (JWTVerificationException e) {
            logger.warn("Cannot extract claim: {}", e.getMessage());
            return null;
        }
    }

    /**
     * Generates a JWT token for the given UserDetails.
     * @param userDetails The user details object.
     * @return The generated JWT token string.
     */
    public String generateToken(UserDetails userDetails) {
        // Extract roles from authorities to store in the token
        String[] roles = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toArray(String[]::new);

        return buildToken(userDetails.getUsername(), roles, jwtExpiration);
    }

    /**
     * Builds the JWT token string with the specified claims, subject, and expiration.
     */
    private String buildToken(String username, String[] roles, long expiration) {
        return JWT.create()
                .withSubject(username)
                .withArrayClaim("roles", roles) // Add roles as a custom claim array
                .withIssuedAt(new Date(System.currentTimeMillis()))
                .withExpiresAt(new Date(System.currentTimeMillis() + expiration))
                .sign(algorithm); // Sign with the initialized algorithm
    }

    /**
     * Validates the JWT token.
     * The verifier.verify() method automatically checks the signature AND expiration.
     * @param token The JWT token string.
     * @param userDetails The user details object.
     * @return true if the token is valid and matches the user, false otherwise.
     */
    public boolean isTokenValid(String token, UserDetails userDetails) {
        try {
            // verifier.verify() checks both signature and expiration
            DecodedJWT decodedJWT = verifier.verify(token);
            String username = decodedJWT.getSubject();
            // Check if the subject matches the user's username
            return (username != null && username.equals(userDetails.getUsername()));
        } catch (JWTVerificationException e) {
            logger.warn("Token validation failed: {}", e.getMessage());
            return false;
        }
    }

    /**
     * Checks if the token is expired.
     * @param token The JWT token string.
     * @return true if expired, false otherwise.
     */
    public boolean isTokenExpired(String token) {
        try {
            DecodedJWT decodedJWT = verifier.verify(token);
            return decodedJWT.getExpiresAt().before(new Date());
        } catch (JWTVerificationException e) {
            // If verification fails (e.g., signature invalid, or already expired),
            // we can consider it "expired" or at least invalid.
            return true;
        }
    }
}

