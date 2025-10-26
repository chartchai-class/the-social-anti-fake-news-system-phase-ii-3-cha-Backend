package se331.backend.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import se331.backend.security.user.User;

import java.time.LocalDateTime;

@Data
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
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
    @CreatedDate
    LocalDateTime createdAt;

    @Builder.Default
    Boolean isDeleted = false;

    public enum Status {
        FAKE, NOT_FAKE, UNDECIDED
    }

}

