package se331.backend.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Exclude
    Long id;
    String name;
    String comment;
    String imageUrl;
    LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    VoteType vote;

    @ManyToOne
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    News news;

    public enum VoteType {
        FAKE,
        NOT_FAKE
    }

    @PrePersist
    public void prePersist() {
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
    }
}
