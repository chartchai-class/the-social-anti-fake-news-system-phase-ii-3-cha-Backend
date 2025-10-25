package se331.backend.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import se331.backend.security.user.User; // <<< ENSURE THIS IMPORT IS PRESENT

import java.time.LocalDateTime;

@Data
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class) // Needed for @CreatedDate
public class News {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Exclude
    Long id;

    String topic;

    @Column(columnDefinition = "TEXT")
    String shortDetail; // Use camelCase

    @Column(columnDefinition = "TEXT")
    String fullDetail; // Use camelCase

    String imageNews; // Consider renaming to imageUrl

    @Enumerated(EnumType.STRING)
    @Builder.Default
    Status status = Status.UNDECIDED;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reporter_id")
    User reporter; // Field using the User class

    @CreatedDate
    LocalDateTime createdAt;

    @Builder.Default
    Boolean isDeleted = false;

    // Inner enum
    public enum Status {
        FAKE, NOT_FAKE, UNDECIDED
    }

}

