package se331.backend.security.user;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/**
 * Repository interface for the User entity.
 * JpaRepository provides standard CRUD operations (Create, Read, Update, Delete).
 */
public interface UserRepository extends JpaRepository<User, Integer> {

    /**
     * Finds a user by their email address (which is used as the username).
     *
     * @param email The email address to search for.
     * @return An Optional containing the User if found, otherwise an empty Optional.
     */
    Optional<User> findByEmail(String email);

}

