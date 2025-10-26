package se331.backend.security.user;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/**
 * Repository interface for User entity.
 * Spring Data JPA will automatically create the implementation.
 */
public interface UserRepository extends JpaRepository<User, Integer> {

    /**
     * Finds a user by their email address.
     * This will be used by our UserDetailsService for authentication.
     *
     * @param email The email address to search for.
     * @return An Optional containing the User if found.
     */
    Optional<User> findByEmail(String email);
}

