package se331.backend.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import se331.backend.entity.Comment;
import se331.backend.entity.News;
import se331.backend.repository.CommentRepository;
import se331.backend.repository.NewsRepository;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class InitApp implements ApplicationListener<ApplicationReadyEvent> {
    final NewsRepository newsRepository;
    final CommentRepository commentRepository;

    @Override
    @Transactional
    public void onApplicationEvent(ApplicationReadyEvent applicationReadyEvent) {
        News n1 = newsRepository.save(News.builder()
                .topic("Elephants seen flying over Bangkok")
                .shortDetail("Brief summary about elephants seen flying over bangkok.")
                .fullDetail("Reports have emerged about elephants seen flying over bangkok, drawing widespread attention and debate. Eyewitnesses describe unusual details and stories that quickly spread across local and international media.\n\nSocial media platforms were flooded with posts, videos, and photos, many of which went viral within hours. Some users expressed excitement and curiosity, while others raised doubts about the authenticity of the claims.\n\nExperts and officials have weighed in, offering explanations ranging from scientific reasoning to cultural interpretations. While some insist the phenomenon could be plausible, skeptics argue there is little to no solid evidence.")
                .reporter("Noah Brown")
                .createdAt(LocalDateTime.parse("2025-07-30T08:30:00"))
                .status(News.Status.FAKE)
                .imageNews("https://i.imghippo.com/files/nQC9333Nwc.png")
                .build());

        News n2 = newsRepository.save(News.builder()
                .topic("New study finds chocolate is a vegetable")
                .shortDetail("Brief summary about new study finds chocolate is a vegetable.")
                .fullDetail("Reports have emerged about new study finds chocolate is a vegetable, drawing widespread attention and debate. Eyewitnesses describe unusual details and stories that quickly spread across local and international media.\n\nSocial media platforms were flooded with posts, videos, and photos, many of which went viral within hours. Some users expressed excitement and curiosity, while others raised doubts about the authenticity of the claims.\n\nExperts and officials have weighed in, offering explanations ranging from scientific reasoning to cultural interpretations. While some insist the phenomenon could be plausible, skeptics argue there is little to no solid evidence.\n\nIn response, journalists and researchers have begun fact-checking the claims, compiling data and comparing with historical precedents. The controversy has also sparked memes, jokes, and creative artworks across the internet.\n\nAs the debate continues, the story of this event remains a talking point. Regardless of whether it is confirmed as true or dismissed as a hoax, it has captured the imagination of people worldwide.")
                .reporter("Somchai S.")
                .createdAt(LocalDateTime.parse("2025-07-29T03:00:00"))
                .status(News.Status.NOT_FAKE)
                .imageNews("https://media.cnn.com/api/v1/images/stellar/prod/gettyimages-1488688505.jpg?q=w_1160,c_fill/f_webp")
                .build());

        commentRepository.save(Comment.builder()
                .name("Kenji Tanaka")
                .vote(Comment.VoteType.FAKE)
                .comment("Pretty sure this is satire.")
                .news(n1)
                .createdAt(LocalDateTime.parse("2025-07-30T15:33:00"))
                .build());

        commentRepository.save(Comment.builder()
                .name("Mariya Petrov")
                .vote(Comment.VoteType.FAKE)
                .comment("Pretty sure this is satire.")
                .imageUrl("https://example.com/images/proof1.jpg")
                .news(n1)
                .createdAt(LocalDateTime.parse("2025-07-30T15:36:00"))
                .build());

        commentRepository.save(Comment.builder()
                .name("Thabo N.")
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Local news mentioned something like this.")
                .imageUrl("https://example.com/images/screenshot.jpg")
                .news(n1)
                .createdAt(LocalDateTime.parse("2025-07-30T15:39:00"))
                .build());

    }
}
