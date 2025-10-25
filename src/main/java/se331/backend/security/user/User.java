package se331.backend.security.user;

import jakarta.persistence.*;
import lombok.*;
// Import News entity later if you add the inverse relationship
// import se331.backend.entity.News;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "_user") // Using "_user" to avoid potential SQL keyword conflicts
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Use GenerationType.IDENTITY for auto-increment IDs
    private Integer id;

    private String firstname;
    private String lastname;

    @Column(unique = true, nullable = false)
    private String email; // Using email as the unique identifier and username

    @Column(nullable = false)
    private String password;

    private String profileImageUrl; // Path or URL to the user's profile image

    @Builder.Default
    private Boolean enabled = true; // Users are enabled by default after registration

    @Enumerated(EnumType.STRING)
    @ElementCollection(fetch = FetchType.EAGER) // Fetch roles eagerly as they are needed for security
    @CollectionTable(name = "user_roles", joinColumns = @JoinColumn(name = "user_id")) // Optional: Customize table name
    @Column(name = "role") // Optional: Customize column name
    @Builder.Default
    private List<Role> roles = new ArrayList<>();

    // Optional: If a user can report multiple news items
    // @OneToMany(mappedBy = "reporter")
    // @Builder.Default
    // private List<News> reportedNews = new ArrayList<>();


    // --- UserDetails Implementation ---

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Map the Role enum to Spring Security's GrantedAuthority
        return this.roles.stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.name())) // Prefix roles with "ROLE_"
                .collect(Collectors.toList());
    }

    @Override
    public String getPassword() {
        return this.password;
    }

    @Override
    public String getUsername() {
        // Use email as the username for Spring Security context
        return this.email;
    }

    // Default implementations - can be customized later if needed
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return this.enabled;
    }
}

