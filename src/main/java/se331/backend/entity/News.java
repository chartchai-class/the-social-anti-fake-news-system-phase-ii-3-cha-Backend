package se331.backend.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;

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

    String reporter;


    LocalDateTime createdAt;

    @Builder.Default
    Boolean isDeleted = false;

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
