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
        // The first names and last names are updated to match the original data source.

        // 1. ADMIN USER: Has all roles (ADMIN, MEMBER, READER)
        User adminUser = User.builder()
                .firstname("System")
                .lastname("Admin")
                .email("admin@cbsd.com")
                .password(passwordEncoder.encode("admin")) // Hashed Password: admin
                .profileImageUrl("https://placehold.co/100x100/19B917/white?text=A")
                .enabled(true)
                .build();
        adminUser.getRoles().addAll(List.of(Role.ADMIN, Role.MEMBER, Role.READER));
        adminUser = userRepository.save(adminUser);

        // 2. MEMBER USER: Can post news (MEMBER, READER)
        User memberUser = User.builder()
                .firstname("Noah") // Using name from the old code source
                .lastname("Brown") // Using name from the old code source
                .email("member@cbsd.com")
                .password(passwordEncoder.encode("member")) // Hashed Password: member
                .profileImageUrl("https://placehold.co/100x100/007bff/white?text=N")
                .enabled(true)
                .build();
        memberUser.getRoles().add(Role.MEMBER);
        memberUser.getRoles().add(Role.READER);
        memberUser = userRepository.save(memberUser);

        // 3. READER USER: Can only view and vote (READER)
        User readerUser = User.builder()
                .firstname("Somchai") // Using name from the old code source
                .lastname("S.") // Using name from the old code source
                .email("reader@cbsd.com")
                .password(passwordEncoder.encode("reader")) // Hashed Password: reader
                .profileImageUrl("https://placehold.co/100x100/ffc107/black?text=S")
                .enabled(true)
                .build();
        readerUser.getRoles().add(Role.READER);
        readerUser = userRepository.save(readerUser);

        // --- STEP 2: CREATE NEWS (Linked to User Entities) ---
        // News 1: Reported by Member (Noah Brown)
        newsRepository.save(News.builder()
                .topic("Elephants seen flying over Bangkok")
                .shortDetail("A herd of elephants was reportedly seen flying in a V-formation over the capital city, dazzling onlookers.")
                .fullDetail("Eyewitnesses claim to have seen a group of elephants with large, feathery wings soaring high above the city's skyline. The event, which has yet to be confirmed by official sources, has sparked widespread debate on social media.")
                .reporter(memberUser) // LINKED TO MEMBER USER
                .createdAt(LocalDateTime.parse("2025-07-30T08:30:00"))
                .status(News.Status.FAKE)
                .imageNews("https://i.imghippo.com/files/nQC9333Nwc.png")
                .build());

        // News 2: Reported by Admin
        newsRepository.save(News.builder()
                .topic("New study finds chocolate is a vegetable")
                .shortDetail("A groundbreaking study published in a scientific journal suggests chocolate can be reclassified as a vegetable.")
                .fullDetail("Reports have emerged about new study finds chocolate is a vegetable, drawing widespread attention and debate. Researchers from the Institute of Fictional Sciences have concluded that because chocolate comes from a cacao bean, which is a plant, it should be considered a vegetable.")
                .reporter(adminUser) // LINKED TO ADMIN USER
                .createdAt(LocalDateTime.parse("2025-07-29T03:00:00"))
                .status(News.Status.NOT_FAKE)
                .imageNews("https://media.cnn.com/api/v1/images/stellar/prod/gettyimages-1488688505.jpg?q=w_1160,c_fill/f_webp")
                .build());

        // News 3: Reported by Reader
        newsRepository.save(News.builder()
                .topic("The moon is made of green cheese, says astronaut")
                .shortDetail("An anonymous astronaut claims the moon's surface is entirely composed of green cheese, contrary to scientific consensus.")
                .fullDetail("During a secret interview, a retired astronaut, who wishes to remain anonymous, stated that all lunar missions have been a cover-up to hide the fact that the moon is, in fact, a giant block of green cheese. NASA has not yet commented on the claim.")
                .reporter(readerUser) // LINKED TO READER USER
                .createdAt(LocalDateTime.now())
                .status(News.Status.FAKE)
                .imageNews("https://lightsinthedark.com/wp-content/uploads/2015/11/green-moon.jpg")
                .build());
    }
}
