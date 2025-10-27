package se331.backend.entity;

import jakarta.persistence.*;
import lombok.*;
import se331.backend.security.user.User;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(
        uniqueConstraints = @UniqueConstraint(columnNames = {"news_id", "voter_id"})
)
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Exclude
    Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "voter_id")
    User voter;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "news_id")
    News news;

    @Enumerated(EnumType.STRING)
    VoteType vote;

    @Column(columnDefinition = "TEXT")
    String comment;

    LocalDateTime createdAt;

    public enum VoteType {
        FAKE, NOT_FAKE
    }

    @ElementCollection
    List<String> imageUrl;

    @Builder.Default
    private Boolean isDeleted = false;

    @PrePersist
    public void prePersist() {
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
    }
}

