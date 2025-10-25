package se331.backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.catalina.User;

import java.time.LocalDateTime;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    String vote;
    String text;
    String imageUrl;
    LocalDateTime createdAt;

    @ManyToOne
    News news;  // คอมเมนต์นี้อยู่ในข่าวไหน

    @ManyToOne
    User user;  // ใครเป็นคนคอมเมนต์
}
