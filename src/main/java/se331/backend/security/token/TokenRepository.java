package se331.backend.security.token;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

/**
 * Repository for managing issued JWT tokens in the database.
 */
public interface TokenRepository extends JpaRepository<Token, Integer> {

    /**
     * Retrieves all valid (non-expired, non-revoked) tokens for a specific user.
     * @param userId The ID of the user.
     * @return A list of valid tokens.
     */
    @Query("""
        SELECT t FROM Token t INNER JOIN User u ON t.user.id = u.id
        WHERE u.id = :userId AND (t.expired = false AND t.revoked = false)
    """)
    List<Token> findAllValidTokenByUser(@Param("userId") Integer userId);

    /**
     * Finds a specific token by its string value.
     */
    Optional<Token> findByToken(String token);
}
