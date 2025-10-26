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
    String short_detail;

    @Column(columnDefinition = "TEXT")
    String full_detail;
    String imageNews;
    @Enumerated(EnumType.STRING)
    @Builder.Default
    Status status = Status.UNDECIDED;

    String reporter;

    @CreatedDate
    LocalDateTime createdAt;

    Boolean isDeleted = false;

    //เก็บจำนวนโหวด
    @Builder.Default
    long votesFake = 0;
    @Builder.Default
    long votesNotFake = 0;

    public enum Status {
        FAKE, NOT_FAKE, UNDECIDED
    }

}
