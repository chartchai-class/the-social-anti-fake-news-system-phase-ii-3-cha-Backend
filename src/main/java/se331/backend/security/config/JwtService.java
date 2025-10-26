package se331.backend.security.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * Service responsible for all JWT-related operations using io.jsonwebtoken (jjwt).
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

    /**
     * Extracts the username (subject) from the JWT token.
     */
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    /**
     * Extracts a specific claim from the JWT token using a claims resolver function.
     */
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        if (claims == null) {
            return null;
        }
        try {
            return claimsResolver.apply(claims);
        } catch (Exception e) {
            logger.error("Could not extract claim: {}", e.getMessage());
            return null;
        }
    }

    /**
     * Generates a JWT token for the given UserDetails.
     */
    public String generateToken(UserDetails userDetails) {
        return generateToken(new HashMap<>(), userDetails);
    }

    /**
     * Generates a JWT token with extra claims for the given UserDetails.
     */
    public String generateToken(
            Map<String, Object> extraClaims,
            UserDetails userDetails
    ) {
        // Add roles to the claims
        extraClaims.put("roles", userDetails.getAuthorities());
        return buildToken(extraClaims, userDetails, jwtExpiration);
    }

    /**
     * Builds the JWT token string with the specified claims, subject, and expiration.
     */
    private String buildToken(
            Map<String, Object> extraClaims,
            UserDetails userDetails,
            long expiration
    ) {
        return Jwts
                .builder()
                .setClaims(extraClaims)
                .setSubject(userDetails.getUsername()) // Use email as subject
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(getSignInKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * Validates the JWT token against the UserDetails.
     */
    public boolean isTokenValid(String token, UserDetails userDetails) {
        try {
            final String username = extractUsername(token);
            boolean isValid = userDetails != null && username.equals(userDetails.getUsername()) && !isTokenExpired(token);
            if (!isValid) {
                logger.warn("Token validation failed for user: {}. Username match: {}, Expired: {}",
                        (userDetails != null ? userDetails.getUsername() : "null"),
                        (userDetails != null && username.equals(userDetails.getUsername())),
                        isTokenExpired(token));
            }
            return isValid;
        } catch (Exception e) {
            if (e instanceof SignatureException) logger.error("Invalid JWT signature: {}", e.getMessage());
            else if (e instanceof MalformedJwtException) logger.error("Invalid JWT token: {}", e.getMessage());
            else if (e instanceof ExpiredJwtException) logger.warn("JWT token is expired: {}", e.getMessage());
            else if (e instanceof UnsupportedJwtException) logger.error("JWT token is unsupported: {}", e.getMessage());
            else if (e instanceof IllegalArgumentException) logger.error("JWT claims string is empty: {}", e.getMessage());
            else logger.error("Token validation failed: {}", e.getMessage());
            return false;
        }
    }

    /**
     * Checks if the JWT token has expired.
     */
    private boolean isTokenExpired(String token) {
        try {
            Date expiration = extractExpiration(token);
            return expiration != null && expiration.before(new Date());
        } catch (ExpiredJwtException e) {
            return true; // Explicitly handle expired exception
        } catch (Exception e) {
            logger.error("Could not determine token expiration: {}", e.getMessage());
            return true; // Treat as expired if extraction fails for safety
        }
    }

    /**
     * Extracts the expiration date claim from the token.
     */
    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    /**
     * Parses the JWT token string and returns all claims.
     * Uses the modern parserBuilder() syntax.
     */
    private Claims extractAllClaims(String token) {
        try {
            // This is the correct syntax for jjwt 0.12.x
            return Jwts.
                     parser()           // Start building the parser
                    .setSigningKey(getSignInKey()) // Set the secret key
                    .build()                     // Build the JwtParser
                    .parseClaimsJws(token)       // Parse the signed token
                    .getBody();                   // Get the claims payload
        } catch (ExpiredJwtException e) {
            logger.warn("Attempted to parse expired JWT: {}", e.getMessage());
            // Return claims even if expired, let isTokenExpired handle validity check
            return e.getClaims();
        } catch (Exception e) {
            logger.error("Error parsing JWT claims: {}", e.getMessage());
            return null; // Return null if parsing fails for any other reason
        }
    }

    /**
     * Generates the signing key from the base64 encoded secret string.
     */
    private Key getSignInKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}

