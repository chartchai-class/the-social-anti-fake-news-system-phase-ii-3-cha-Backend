package se331.backend.security.user;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// Removed List import
// import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public Page<User> getAllUsers(Role role, Pageable pageable) {
        if (role != null) {
            return userRepository.findAllByRolesContaining(role, pageable);
        } else {
            return userRepository.findAll(pageable);
        }
    }

    public Page<User> findUsers(String keyword, Role role, Pageable pageable) {
        boolean hasKeyword = keyword != null && !keyword.isEmpty();

        if (hasKeyword && role != null) {
            return userRepository.findByFirstnameContainingIgnoreCaseAndRolesContainingOrLastnameContainingIgnoreCaseAndRolesContainingOrEmailContainingIgnoreCaseAndRolesContaining(
                    keyword, role, keyword, role, keyword, role, pageable
            );
        } else if (hasKeyword) {
            return userRepository.findByFirstnameContainingIgnoreCaseOrLastnameContainingIgnoreCaseOrEmailContainingIgnoreCase(
                    keyword, keyword, keyword, pageable
            );
        } else if (role != null) {
            return userRepository.findAllByRolesContaining(role, pageable);
        } else {
            return userRepository.findAll(pageable);
        }
    }

    @Transactional
    public Optional<User> upgradeToMember(Integer userId) {
        return userRepository.findById(userId)
                .map(user -> {
                    if (!user.getRoles().contains(Role.ADMIN) && !user.getRoles().contains(Role.MEMBER)) {
                        user.getRoles().remove(Role.READER);
                        user.getRoles().add(Role.MEMBER);
                        return userRepository.save(user);
                    }
                    return user;
                });
    }

    @Transactional
    public Optional<User> downgradeToReader(Integer userId) {
        return userRepository.findById(userId)
                .map(user -> {
                    if (user.getRoles().contains(Role.MEMBER) && !user.getRoles().contains(Role.ADMIN)) {
                        user.getRoles().remove(Role.MEMBER);
                        if (!user.getRoles().contains(Role.READER)) {
                            user.getRoles().add(Role.READER);
                        }
                        return userRepository.save(user);
                    }
                    return user;
                });
    }

    public Optional<User> getUserById(Integer id) {
        return userRepository.findById(id);
    }
}

