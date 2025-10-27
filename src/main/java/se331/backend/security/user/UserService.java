package se331.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import se331.backend.security.user.Role;
import se331.backend.security.user.User;
import se331.backend.security.user.UserRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public Page<User> getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable);
    }

    public List<User> findUsersByName(String keyword) {
        // NOTE: This requires adding a custom method to your UserRepository.java
        return userRepository.findByFirstnameContainingIgnoreCaseOrLastnameContainingIgnoreCase(keyword, keyword);
    }

    @Transactional
    public Optional<User> upgradeToMember(Integer userId) {
        return userRepository.findById(userId)
                .map(user -> {
                    // Only upgrade if the user does not already have the MEMBER role
                    if (!user.getRoles().contains(Role.MEMBER)) {
                        user.getRoles().add(Role.MEMBER);
                        return userRepository.save(user);
                    }
                    return user;
                });
    }

    public Optional<User> getUserById(Integer id) {
        return userRepository.findById(id);
    }
}

