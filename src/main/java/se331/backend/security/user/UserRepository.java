package se331.backend.security.user;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {

    Optional<User> findByEmail(String email);
    Page<User> findByFirstnameContainingIgnoreCaseOrLastnameContainingIgnoreCaseOrEmailContainingIgnoreCase(
            String firstnameKeyword,
            String lastnameKeyword,
            String emailKeyword,
            Pageable pageable
    );
    Page<User> findAllByRolesContaining(Role role, Pageable pageable);
    Page<User> findByFirstnameContainingIgnoreCaseAndRolesContainingOrLastnameContainingIgnoreCaseAndRolesContainingOrEmailContainingIgnoreCaseAndRolesContaining(
            String firstnameKeyword, Role role1,
            String lastnameKeyword, Role role2,
            String emailKeyword, Role role3,
            Pageable pageable
    );
}

