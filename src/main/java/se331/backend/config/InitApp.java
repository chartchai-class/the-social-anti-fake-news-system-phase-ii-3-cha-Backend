package se331.backend.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import se331.backend.entity.News;
import se331.backend.repository.NewsRepository;
import se331.backend.security.user.Role;
import se331.backend.security.user.User;
import se331.backend.security.user.UserRepository;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class InitApp implements ApplicationListener<ApplicationReadyEvent> {

    // Inject repositories and password encoder
    final NewsRepository newsRepository;
    final UserRepository userRepository;
    final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void onApplicationEvent(ApplicationReadyEvent applicationReadyEvent) {

        // --- STEP 1: CREATE USERS (Admin, Member, Reader) ---
        User adminUser = User.builder()
                .firstname("Admin")
                .lastname("User")
                .email("admin@cbsd.com")
                .password(passwordEncoder.encode("admin")) // Hash the password
                .profileImageUrl("https://placehold.co/100x100/19B917/white?text=A")
                .enabled(true)
                .build();
        adminUser.getRoles().addAll(List.of(Role.ADMIN, Role.MEMBER, Role.READER));
        adminUser = userRepository.save(adminUser);

        User memberUser = User.builder()
                .firstname("Noah")
                .lastname("Brown")
                .email("member@cbsd.com")
                .password(passwordEncoder.encode("member"))
                .profileImageUrl("https://placehold.co/100x100/007bff/white?text=N")
                .enabled(true)
                .build();
        memberUser.getRoles().add(Role.MEMBER);
        memberUser = userRepository.save(memberUser);

        User readerUser = User.builder()
                .firstname("Somchai")
                .lastname("S.")
                .email("reader@cbsd.com")
                .password(passwordEncoder.encode("reader"))
                .profileImageUrl("https://placehold.co/100x100/ffc107/black?text=S")
                .enabled(true)
                .build();
        readerUser.getRoles().add(Role.READER);
        readerUser = userRepository.save(readerUser);

        // --- STEP 2: CREATE NEWS (using the created users as reporters) ---
        // News 1: Reported by Member (Noah Brown)
        newsRepository.save(News.builder()
                .topic("Elephants seen flying over Bangkok")
                .shortDetail("Brief summary about elephants seen flying over bangkok.")
                .fullDetail("Reports have emerged about elephants seen flying over bangkok, drawing widespread attention and debate. Eyewitnesses describe unusual details and stories that quickly spread across local and international media.")
                .reporter(memberUser) // LINKED TO MEMBER ENTITY
                .createdAt(LocalDateTime.parse("2025-07-30T08:30:00"))
                .status(News.Status.FAKE)
                .imageNews("https://i.imghippo.com/files/nQC9333Nwc.png")
                .build());

        // News 2: Reported by Reader (Somchai S.) - NOTE: Only Member/Admin should post, but keeping for data
        newsRepository.save(News.builder()
                .topic("New study finds chocolate is a vegetable")
                .shortDetail("Brief summary about new study finds chocolate is a vegetable.")
                .fullDetail("Researchers from the Institute of Fictional Sciences have concluded that because chocolate comes from a cacao bean, which is a plant, it should be considered a vegetable.")
                .reporter(readerUser) // LINKED TO READER ENTITY
                .createdAt(LocalDateTime.parse("2025-07-29T03:00:00"))
                .status(News.Status.NOT_FAKE)
                .imageNews("https://media.cnn.com/api/v1/images/stellar/prod/gettyimages-1488688505.jpg?q=w_1160,c_fill/f_webp")
                .build());

        // News 3: Reported by Admin
        newsRepository.save(News.builder()
                .topic("Administrator's verified post")
                .shortDetail("This post is certified by the system administrator.")
                .fullDetail("This news item is submitted by the administrator to test role-based permissions and verification flows.")
                .reporter(adminUser) // LINKED TO ADMIN ENTITY
                .createdAt(LocalDateTime.now())
                .status(News.Status.NOT_FAKE)
                .imageNews("https://placehold.co/600x300/17A2B8/white?text=Admin+Post")
                .build());
    }
}
