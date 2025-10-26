package se331.backend.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import se331.backend.security.user.User; 

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class News {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Exclude
    Long id;

    String topic;

    @Column(columnDefinition = "TEXT")
    String shortDetail;

    @Column(columnDefinition = "TEXT")
    String fullDetail;
    String imageNews;
    @Enumerated(EnumType.STRING)
    @Builder.Default
    Status status = Status.UNDECIDED;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reporter_id")
    User reporter; 

    LocalDateTime createdAt;

    @OneToMany(mappedBy = "news", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    List<Comment> comments = new ArrayList<>();

    @Builder.Default
    Boolean isDeleted = false;

    @Builder.Default
    long votesFake = 0;
    @Builder.Default
    long votesNotFake = 0;

    public enum Status {
        FAKE, NOT_FAKE, UNDECIDED
    }
    
    @PrePersist
    public void prePersist() {
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
    }

}

