package se331.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se331.backend.security.user.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {

    Optional<User> findByEmail(String email);
}

