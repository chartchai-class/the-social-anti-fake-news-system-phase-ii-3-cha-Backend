package se331.backend.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import se331.backend.security.user.Role;
import se331.backend.security.user.User;
import se331.backend.security.user.UserDTO;
import se331.backend.security.user.UserService;
import se331.backend.util.LabMapper;

import java.util.List;
@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class AdminController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<?> getAllUsers(
            @RequestParam(value = "page", defaultValue = "0") Integer page,
            @RequestParam(value = "size", defaultValue = "20") Integer size,
            @RequestParam(value = "keyword", required = false) String keyword,
            @RequestParam(value = "role", required = false) String role
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<User> userPage;
        Role roleEnum = null;
        if (role != null && !role.isEmpty() && !role.equalsIgnoreCase("ALL")) {
            try {
                roleEnum = Role.valueOf(role.toUpperCase());
            } catch (IllegalArgumentException e) {
                System.err.println("Invalid role requested: " + role);
                 throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid role value provided");
            }
        }
        userPage = userService.findUsers(keyword, roleEnum, pageable);

        HttpHeaders responseHeaders = new HttpHeaders();
        responseHeaders.set("x-total-count", String.valueOf(userPage.getTotalElements()));
        List<UserDTO> userDtoList = userPage.getContent().stream()
                .map(LabMapper.INSTANCE::toUserDTO)
                .toList();
        return new ResponseEntity<>(userDtoList, responseHeaders, HttpStatus.OK);
    }

    @PutMapping("/{id}/upgrade")
    public ResponseEntity<?> upgradeUserStatus(@PathVariable("id") Integer id) {
        User updatedUser = userService.upgradeToMember(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        return ResponseEntity.ok(LabMapper.INSTANCE.toUserDTO(updatedUser));
    }
    @PutMapping("/{id}/downgrade")
    public ResponseEntity<?> downgradeUserStatus(@PathVariable("id") Integer id) {
        User updatedUser = userService.downgradeToReader(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        return ResponseEntity.ok(LabMapper.INSTANCE.toUserDTO(updatedUser));
    }
}

