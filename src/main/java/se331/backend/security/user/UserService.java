package se331.backend.security.user;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
        return userRepository.findByFirstnameContainingIgnoreCaseOrLastnameContainingIgnoreCase(keyword, keyword);
    }

    @Transactional
    public Optional<User> upgradeToMember(Integer userId) {
        return userRepository.findById(userId)
                .map(user -> {
                    // Only add MEMBER if they don't already have it
                    if (!user.getRoles().contains(Role.MEMBER)) {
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
