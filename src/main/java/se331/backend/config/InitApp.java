package se331.backend.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import se331.backend.entity.Comment;
import se331.backend.entity.News;
import se331.backend.repository.CommentRepository;
import se331.backend.repository.NewsRepository;
import se331.backend.security.user.UserRepository;
import se331.backend.security.user.Role;
import se331.backend.security.user.User;
import se331.backend.service.NewsService;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class InitApp implements ApplicationListener<ApplicationReadyEvent> {

    final NewsRepository newsRepository;
    final CommentRepository commentRepository;
    final UserRepository userRepository;


    @Override
    @Transactional
    public void onApplicationEvent(ApplicationReadyEvent applicationReadyEvent) {

        commentRepository.deleteAll();
        newsRepository.deleteAll();
        userRepository.deleteAll();
        addUser();
        addNews();
        addComments();

    }
    News news1, news2, news3, news4, news5, news6, news7, news8, news9,news10, news11, news12, news13;
    private void addNews() {
        news1 = newsRepository.save(News.builder()
                .topic("Elephants seen flying over Bangkok")
                .shortDetail("A herd of elephants was reportedly seen flying in a V-formation over the capital city, dazzling onlookers.")
                .fullDetail("Reports have emerged about elephants seen flying over bangkok, drawing widespread attention and debate. Eyewitnesses describe unusual details and stories that quickly spread across local and international media.\n\nSocial media platforms were flooded with posts, videos, and photos, many of which went viral within hours. Some users expressed excitement and curiosity, while others raised doubts about the authenticity of the claims.\n\nExperts and officials have weighed in, offering explanations ranging from scientific reasoning to cultural interpretations. While some insist the phenomenon could be plausible, skeptics argue there is little to no solid evidence.")
                .reporter(member1)
                .createdAt(LocalDateTime.parse("2025-07-30T08:30:00"))
                .votesFake(75)
                .votesNotFake(50)
                .status(News.Status.FAKE)
                .imageNews("https://i.imghippo.com/files/nQC9333Nwc.png")
                .build());

        news2 = newsRepository.save(News.builder()
                .topic("New study finds chocolate is a vegetable")
                .shortDetail("A groundbreaking study published in a scientific journal suggests chocolate can be reclassified as a vegetable.")
                .fullDetail("Reports have emerged about new study finds chocolate is a vegetable, drawing widespread attention and debate. Eyewitnesses describe unusual details and stories that quickly spread across local and international media.\n\nSocial media platforms were flooded with posts, videos, and photos, many of which went viral within hours. Some users expressed excitement and curiosity, while others raised doubts about the authenticity of the claims.\n\nExperts and officials have weighed in, offering explanations ranging from scientific reasoning to cultural interpretations. While some insist the phenomenon could be plausible, skeptics argue there is little to no solid evidence.\n\nIn response, journalists and researchers have begun fact-checking the claims, compiling data and comparing with historical precedents. The controversy has also sparked memes, jokes, and creative artworks across the internet.\n\nAs the debate continues, the story of this event remains a talking point. Regardless of whether it is confirmed as true or dismissed as a hoax, it has captured the imagination of people worldwide.")
                .reporter(member2)
                .createdAt(LocalDateTime.parse("2025-07-29T03:00:00"))
                .votesFake(25)
                .votesNotFake(50)
                .status(News.Status.NOT_FAKE)
                .imageNews("https://media.cnn.com/api/v1/images/stellar/prod/gettyimages-1488688505.jpg?q=w_1160,c_fill/f_webp")
                .build());

        news3 = newsRepository.save(News.builder()
                .topic("The moon is made of green cheese, says astronaut")
                .shortDetail("An anonymous astronaut claims the moon's surface is entirely composed of green cheese, contrary to scientific consensus.")
                .fullDetail("Reports have emerged about the moon is made of green cheese, says astronaut, drawing widespread attention and debate. Eyewitnesses describe unusual details and stories that quickly spread across local and international media.\n\nSocial media platforms were flooded with posts, videos, and photos, many of which went viral within hours. Some users expressed excitement and curiosity, while others raised doubts about the authenticity of the claims.\n\nExperts and officials have weighed in, offering explanations ranging from scientific reasoning to cultural interpretations. While some insist the phenomenon could be plausible, skeptics argue there is little to no solid evidence.\n\nIn response, journalists and researchers have begun fact-checking the claims, compiling data and comparing with historical precedents. The controversy has also sparked memes, jokes, and creative artworks across the internet.")
                .reporter(member3)
                .createdAt(LocalDateTime.parse("2025-08-30T09:30:00"))
                .votesFake(86)
                .votesNotFake(43)
                .status(News.Status.FAKE)
                .imageNews("https://lightsinthedark.com/wp-content/uploads/2015/11/green-moon.jpg")
                .build());

        news4 = newsRepository.save(News.builder()
                .topic("Local cat runs for mayor")
                .shortDetail("Brief summary about local cat runs for mayor.")
                .fullDetail("Reports have emerged about local cat runs for mayor, drawing widespread attention and debate. Eyewitnesses describe unusual details and stories that quickly spread across local and international media.\n\nSocial media platforms were flooded with posts, videos, and photos, many of which went viral within hours. Some users expressed excitement and curiosity, while others raised doubts about the authenticity of the claims.\n\nExperts and officials have weighed in, offering explanations ranging from scientific reasoning to cultural interpretations. While some insist the phenomenon could be plausible, skeptics argue there is little to no solid evidence.\n\nIn response, journalists and researchers have begun fact-checking the claims, compiling data and comparing with historical precedents. The controversy has also sparked memes, jokes, and creative artworks across the internet.\n\nAs the debate continues, the story of this event remains a talking point. Regardless of whether it is confirmed as true or dismissed as a hoax, it has captured the imagination of people worldwide.")
                .reporter(member4)
                .createdAt(LocalDateTime.parse("2025-08-15T11:48:00"))
                .votesFake(75)
                .votesNotFake(112)
                .status(News.Status.NOT_FAKE)
                .imageNews("https://s.hdnux.com/photos/01/14/67/13/20148988/10/960x0.webp")
                .build());

        news5 = newsRepository.save(News.builder()
                .topic("Statue of Liberty moves to New Jersey")
                .shortDetail("Brief summary about statue of liberty moves to new jersey.")
                .fullDetail("Reports have emerged about statue of liberty moves to new jersey, drawing widespread attention and debate. Eyewitnesses describe unusual details and stories that quickly spread across local and international media.\n\nSocial media platforms were flooded with posts, videos, and photos, many of which went viral within hours. Some users expressed excitement and curiosity, while others raised doubts about the authenticity of the claims.\n\nExperts and officials have weighed in, offering explanations ranging from scientific reasoning to cultural interpretations. While some insist the phenomenon could be plausible, skeptics argue there is little to no solid evidence.\n\nIn response, journalists and researchers have begun fact-checking the claims, compiling data and comparing with historical precedents. The controversy has also sparked memes, jokes, and creative artworks across the internet.\n\nAs the debate continues, the story of this event remains a talking point. Regardless of whether it is confirmed as true or dismissed as a hoax, it has captured the imagination of people worldwide.")
                .reporter(member5)
                .createdAt(LocalDateTime.parse("2025-07-26T14:45:00"))
                .votesFake(125)
                .votesNotFake(79)
                .status(News.Status.FAKE)
                .imageNews("https://upload.wikimedia.org/wikipedia/commons/6/6b/Liberty_Island_photo_Don_Ramey_Logan.jpg")
                .build());

        news6 = newsRepository.save(News.builder()
                .topic("The sun will be purple tomorrow")
                .shortDetail("Brief summary about the sun will be purple tomorrow.")
                .fullDetail("Reports have emerged about the sun will be purple tomorrow, drawing widespread attention and debate. Eyewitnesses describe unusual details and stories that quickly spread across local and international media.\n\nSocial media platforms were flooded with posts, videos, and photos, many of which went viral within hours. Some users expressed excitement and curiosity, while others raised doubts about the authenticity of the claims.\n\nExperts and officials have weighed in, offering explanations ranging from scientific reasoning to cultural interpretations. While some insist the phenomenon could be plausible, skeptics argue there is little to no solid evidence.")
                .reporter(member3)
                .createdAt(LocalDateTime.parse("2025-07-25T19:00:00"))
                .votesFake(150)
                .votesNotFake(84)
                .status(News.Status.FAKE)
                .imageNews("https://www.treehugger.com/thmb/CuTzoTtXv9ThPkwdSxHREceRFU8=/750x0/filters:no_upscale():max_bytes(150000):strip_icc():format(webp)/scenic-view-of-silhouette-mountains-against-sky-during-sunset-1325186919-166516c836d644dd953f34a3b7fe9c7f.jpg")
                .build());

        news7 = newsRepository.save(News.builder()
                .topic("Dogs can now speak human languages")
                .shortDetail("Brief summary about dogs can now speak human languages.")
                .fullDetail("Reports have emerged about dogs can now speak human languages, drawing widespread attention and debate. Eyewitnesses describe unusual details and stories that quickly spread across local and international media.\n\nSocial media platforms were flooded with posts, videos, and photos, many of which went viral within hours. Some users expressed excitement and curiosity, while others raised doubts about the authenticity of the claims.\n\nExperts and officials have weighed in, offering explanations ranging from scientific reasoning to cultural interpretations. While some insist the phenomenon could be plausible, skeptics argue there is little to no solid evidence.\n\nIn response, journalists and researchers have begun fact-checking the claims, compiling data and comparing with historical precedents. The controversy has also sparked memes, jokes, and creative artworks across the internet.\n\nAs the debate continues, the story of this event remains a talking point. Regardless of whether it is confirmed as true or dismissed as a hoax, it has captured the imagination of people worldwide.")
                .reporter(member1)
                .createdAt(LocalDateTime.parse("2025-07-24T10:30:00"))
                .votesFake(50)
                .votesNotFake(90)
                .status(News.Status.NOT_FAKE)
                .imageNews("https://static.independent.co.uk/s3fs-public/thumbnails/image/2016/08/30/14/mridogs.jpg?quality=75&width=1250&crop=3%3A2%2Csmart&auto=webp")
                .build());

        news8 = newsRepository.save(News.builder()
                .topic("Earth is actually a cube, new satellite data suggests")
                .shortDetail("Brief summary about earth is actually a cube, new satellite data suggests.")
                .fullDetail("Reports have emerged about earth is actually a cube, new satellite data suggests, drawing widespread attention and debate. Eyewitnesses describe unusual details and stories that quickly spread across local and international media.\n\nSocial media platforms were flooded with posts, videos, and photos, many of which went viral within hours. Some users expressed excitement and curiosity, while others raised doubts about the authenticity of the claims.\n\nExperts and officials have weighed in, offering explanations ranging from scientific reasoning to cultural interpretations. While some insist the phenomenon could be plausible, skeptics argue there is little to no solid evidence.\n\nIn response, journalists and researchers have begun fact-checking the claims, compiling data and comparing with historical precedents. The controversy has also sparked memes, jokes, and creative artworks across the internet.\n\nAs the debate continues, the story of this event remains a talking point. Regardless of whether it is confirmed as true or dismissed as a hoax, it has captured the imagination of people worldwide.")
                .reporter(member2)
                .createdAt(LocalDateTime.parse("2025-07-30T08:30:00"))
                .votesFake(75)
                .votesNotFake(50)
                .status(News.Status.FAKE)
                .imageNews("https://images.saymedia-content.com/.image/c_limit%2Ccs_srgb%2Cq_auto:eco%2Cw_673/MjEwNzAwNTIxMzMyMzUyODQ5/the-earth-cube-planet.webp")
                .build());

        news9 = newsRepository.save(News.builder()
                .topic("Antarctica has been sold to a private company")
                .shortDetail("Brief summary about antarctica has been sold to a private company.")
                .fullDetail("Reports have emerged about antarctica has been sold to a private company, drawing widespread attention and debate. Eyewitnesses describe unusual details and stories that quickly spread across local and international media.\n\nSocial media platforms were flooded with posts, videos, and photos, many of which went viral within hours. Some users expressed excitement and curiosity, while others raised doubts about the authenticity of the claims.\n\nExperts and officials have weighed in, offering explanations ranging from scientific reasoning to cultural interpretations. While some insist the phenomenon could be plausible, skeptics argue there is little to no solid evidence.")
                .reporter(member5)
                .createdAt(LocalDateTime.parse("2025-07-22T10:30:00"))
                .votesFake(95)
                .votesNotFake(38)
                .status(News.Status.FAKE)
                .imageNews("https://aebc975c.delivery.rocketcdn.me/wp-content/uploads/2024/09/062_SO200124_Antarctica_Ross-Sea_Foyn-Island%C2%A9PONANT_Photo-Ambassador_Cindy-Miller-Hopkins-3-2.jpg.webp")
                .build());

        news10 = newsRepository.save(News.builder()
                .topic("Scientists invent a pill for instant knowledge")
                .shortDetail("Brief summary about scientists invent a pill for instant knowledge.")
                .fullDetail("Reports have emerged about scientists invent a pill for instant knowledge, drawing widespread attention and debate. Eyewitnesses describe unusual details and stories that quickly spread across local and international media.\n\nSocial media platforms were flooded with posts, videos, and photos, many of which went viral within hours. Some users expressed excitement and curiosity, while others raised doubts about the authenticity of the claims.\n\nExperts and officials have weighed in, offering explanations ranging from scientific reasoning to cultural interpretations. While some insist the phenomenon could be plausible, skeptics argue there is little to no solid evidence.")
                .reporter(member4)
                .createdAt(LocalDateTime.parse("2025-07-21T15:56:00"))
                .votesFake(96)
                .votesNotFake(105)
                .status(News.Status.NOT_FAKE)
                .imageNews("https://www.verywellmind.com/thmb/VWsMCGn5ffLNC4OtNZd7DvuQXSs=/750x0/filters:no_upscale():max_bytes(150000):strip_icc():format(webp)/GettyImages-153251304-58d2d5085f9b584683e7ce29.jpg")
                .build());

        news11 = newsRepository.save(News.builder()
                .topic("Time traveler spotted at 1920s jazz club")
                .shortDetail("Brief summary about time traveler spotted at 1920s jazz club.")
                .fullDetail("Reports have emerged about time traveler spotted at 1920s jazz club, drawing widespread attention and debate. Eyewitnesses describe unusual details and stories that quickly spread across local and international media.\n\nSocial media platforms were flooded with posts, videos, and photos, many of which went viral within hours. Some users expressed excitement and curiosity, while others raised doubts about the authenticity of the claims.\n\nExperts and officials have weighed in, offering explanations ranging from scientific reasoning to cultural interpretations. While some insist the phenomenon could be plausible, skeptics argue there is little to no solid evidence.")
                .reporter(member1)
                .createdAt(LocalDateTime.parse("2025-06-20T01:20:00"))
                .votesFake(95)
                .votesNotFake(38)
                .status(News.Status.FAKE)
                .imageNews("https://cdn.vox-cdn.com/thumbor/OzXAwUToxJwHAXV1Qlb6CVODihQ=/0x0:800x605/970x728/filters:focal(336x239:464x367):format(webp):no_upscale()/cdn.vox-cdn.com/uploads/chorus_image/image/62585574/Club_Alabam.0.0.jpg")
                .build());

        news12 = newsRepository.save(News.builder()
                .topic("World’s largest pizza baked in Italy")
                .shortDetail("Brief summary about world’s largest pizza baked in italy.")
                .fullDetail("Reports have emerged about world’s largest pizza baked in italy, drawing widespread attention and debate. Eyewitnesses describe unusual details and stories that quickly spread across local and international media.\n\nSocial media platforms were flooded with posts, videos, and photos, many of which went viral within hours. Some users expressed excitement and curiosity, while others raised doubts about the authenticity of the claims.\n\nExperts and officials have weighed in, offering explanations ranging from scientific reasoning to cultural interpretations. While some insist the phenomenon could be plausible, skeptics argue there is little to no solid evidence.\n\nIn response, journalists and researchers have begun fact-checking the claims, compiling data and comparing with historical precedents. The controversy has also sparked memes, jokes, and creative artworks across the internet.")
                .reporter(member2)
                .createdAt(LocalDateTime.parse("2025-07-19T14:40:00"))
                .votesFake(83)
                .votesNotFake(75)
                .status(News.Status.FAKE)
                .imageNews("https://i.dailymail.co.uk/i/pix/2012/12/14/article-0-1683CDB8000005DC-258_634x354.jpg")
                .build());
        news13 = newsRepository.save(News.builder()
                .topic("Aliens demand Wi-Fi password over radio signal")
                .shortDetail("Brief summary about aliens demand wi-fi password over radio signal.")
                .fullDetail("Reports have emerged about aliens demand wi-fi password over radio signal, drawing widespread attention and debate. Eyewitnesses describe unusual details and stories that quickly spread across local and international media.\n\nSocial media platforms were flooded with posts, videos, and photos, many of which went viral within hours. Some users expressed excitement and curiosity, while others raised doubts about the authenticity of the claims.\n\nExperts and officials have weighed in, offering explanations ranging from scientific reasoning to cultural interpretations. While some insist the phenomenon could be plausible, skeptics argue there is little to no solid evidence.\n\nIn response, journalists and researchers have begun fact-checking the claims, compiling data and comparing with historical precedents. The controversy has also sparked memes, jokes, and creative artworks across the internet.")
                .reporter(member3)
                .createdAt(LocalDateTime.parse("2025-07-18T16:40:00"))
                .votesFake(65)
                .votesNotFake(34)
                .status(News.Status.FAKE)
                .imageNews("https://ichef.bbci.co.uk/news/800/cpsprodpb/ECF6/production/_100026606_gettyimages-810446884.jpg.webp")
                .build());
    }

    User admin,reader1, reader2, reader3, reader4, reader5, member1, member2, member3, member4,member5;
    private void addUser() {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        admin = User.builder()
                .firstname("Admin")
                .lastname("Admin")
                .email("admin@gmail.com")
                .password(encoder.encode("admin"))
                .profileImageUrl("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcS3YtdP5tbcseDSZi6jSRMjJyOIpLn3C-mX8773RU2MxdJzdyLdocWgMaBWBLphAKv8zIo&usqp=CAU")
                .enabled(true)
                .build();
        admin.getRoles().add(Role.ADMIN);
        admin.getRoles().add(Role.READER);
        admin.getRoles().add(Role.MEMBER);

        reader1 = User.builder()
                .firstname("John")
                .lastname("Zeena")
                .email("reader1@gmail.com")
                .password(encoder.encode("reader1"))
                .profileImageUrl("https://i.mydramalist.com/0wyJzO_5c.jpg")
                .enabled(true)
                .build();
        reader1.getRoles().add(Role.READER);

        reader2 = User.builder()
                .firstname("Jane")
                .lastname("Nunbo")
                .email("reader2@gmail.com")
                .password(encoder.encode("reader2"))
                .profileImageUrl("https://i.pinimg.com/736x/19/b8/d9/19b8d9d9d1ee295e5c70014d439072eb.jpg")
                .enabled(true)
                .build();
        reader2.getRoles().add(Role.READER);

        reader3 = User.builder()
                .firstname("Alice")
                .lastname("Wonder")
                .email("reader3@gmail.com")
                .password(encoder.encode("reader3"))
                .profileImageUrl("https://i.pinimg.com/736x/19/b8/d9/19b8d9d9d1ee295e5c70014d439072eb.jpg")
                .enabled(true)
                .build();
        reader3.getRoles().add(Role.READER);

        reader4 = User.builder()
                .firstname("Bob")
                .lastname("Beater")
                .email("reader4@gmail.com")
                .password(encoder.encode("reader4"))
                .profileImageUrl("https://i.mydramalist.com/0wyJzO_5c.jpg")
                .enabled(true)
                .build();
        reader4.getRoles().add(Role.READER);

        reader5 = User.builder()
                .firstname("Bee")
                .lastname("Ber")
                .email("reader5@gmail.com")
                .password(encoder.encode("reader5"))
                .profileImageUrl("https://i.pinimg.com/736x/19/b8/d9/19b8d9d9d1ee295e5c70014d439072eb.jpg")
                .enabled(true)
                .build();
        reader5.getRoles().add(Role.READER);

        member1 = User.builder()
                .firstname("Mike")
                .lastname("Lanner")
                .email("member1@gmail.com")
                .password(encoder.encode("member1"))
                .profileImageUrl("https://i.mydramalist.com/0wyJzO_5c.jpg")
                .enabled(true)
                .build();
        member1.getRoles().add(Role.MEMBER);

        member2 = User.builder()
                .firstname("Sara")
                .lastname("Soon")
                .email("member2@gmail.com")
                .password(encoder.encode("member2"))
                .profileImageUrl("https://i.pinimg.com/736x/19/b8/d9/19b8d9d9d1ee295e5c70014d439072eb.jpg")
                .enabled(true)
                .build();
        member2.getRoles().add(Role.MEMBER);

        member3 = User.builder()
                .firstname("Tom")
                .lastname("Jerry")
                .email("member3@gmail.com")
                .password(encoder.encode("member3"))
                .profileImageUrl("https://i.mydramalist.com/0wyJzO_5c.jpg")
                .enabled(true)
                .build();
        member3.getRoles().add(Role.MEMBER);

        member4 = User.builder()
                .firstname("Jim")
                .lastname("My")
                .email("member4@gmail.com")
                .password(encoder.encode("member3"))
                .profileImageUrl("https://i.mydramalist.com/0wyJzO_5c.jpg")
                .enabled(true)
                .build();
        member4.getRoles().add(Role.MEMBER);

        member5 = User.builder()
                .firstname("Jhone")
                .lastname("Doe")
                .email("member5@gmail.com")
                .password(encoder.encode("member3"))
                .profileImageUrl("https://i.mydramalist.com/0wyJzO_5c.jpg")
                .enabled(true)
                .build();
        member3.getRoles().add(Role.MEMBER);

        userRepository.save(admin);
        userRepository.save(member1);
        userRepository.save(member2);
        userRepository.save(member3);
        userRepository.save(member4);
        userRepository.save(member5);
        userRepository.save(reader1);
        userRepository.save(reader2);
        userRepository.save(reader3);
        userRepository.save(reader4);
        userRepository.save(reader5);
    }

    private void addComments() {
        commentRepository.save(Comment.builder()
                        .news(news1)
                        .voter(reader1)
                        .vote(Comment.VoteType.FAKE)
                        .comment("No way this is real")
                        .createdAt(LocalDateTime.parse("2025-07-30T15:33:00"))
                        .build());

        commentRepository.save(Comment.builder()
                .news(news1)
                .voter(reader2)
                .vote(Comment.VoteType.FAKE)
                .comment("Pretty sure this is satire.")
                .createdAt(LocalDateTime.parse("2025-07-29T15:33:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news1)
                .voter(reader3)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Local news mentioned something like this.")
                .createdAt(LocalDateTime.parse("2025-07-30T15:39:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news1)
                .voter(reader5)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Pagination test comment #2 (Not Fake)")
                .createdAt(LocalDateTime.parse("2025-07-30T15:42:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news1)
                .voter(member1)
                .vote(Comment.VoteType.FAKE)
                .comment("Pagination test comment #3 (Fake)")
                .createdAt(LocalDateTime.parse("2025-07-30T15:46:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news1)
                .voter(member2)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Pagination test comment #4 (Not Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T15:50:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news1)
                .voter(member3)
                .vote(Comment.VoteType.FAKE)
                .comment("Pagination test comment #5 (Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T15:54:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news1)
                .voter(member4)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Pagination test comment #6 (Not Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T15:58:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news1)
                .voter(member5)
                .vote(Comment.VoteType.FAKE)
                .comment("Pagination test comment #7 (Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T16:02:00"))
                .build());

        commentRepository.save(Comment.builder()
                .news(news2)
                .voter(reader1)
                .vote(Comment.VoteType.FAKE)
                .comment("No way this is real")
                .createdAt(LocalDateTime.parse("2025-07-30T15:33:00"))
                .build());

        commentRepository.save(Comment.builder()
                .news(news2)
                .voter(reader2)
                .vote(Comment.VoteType.FAKE)
                .comment("Pretty sure this is satire.")
                .createdAt(LocalDateTime.parse("2025-07-29T15:33:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news2)
                .voter(reader3)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Local news mentioned something like this.")
                .createdAt(LocalDateTime.parse("2025-07-30T15:39:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news2)
                .voter(reader5)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Pagination test comment #2 (Not Fake)")
                .createdAt(LocalDateTime.parse("2025-07-30T15:42:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news2)
                .voter(member1)
                .vote(Comment.VoteType.FAKE)
                .comment("Pagination test comment #3 (Fake)")
                .createdAt(LocalDateTime.parse("2025-07-30T15:46:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news2)
                .voter(member2)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Pagination test comment #4 (Not Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T15:50:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news2)
                .voter(member3)
                .vote(Comment.VoteType.FAKE)
                .comment("Pagination test comment #5 (Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T15:54:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news2)
                .voter(member4)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Pagination test comment #6 (Not Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T15:58:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news2)
                .voter(member5)
                .vote(Comment.VoteType.FAKE)
                .comment("Pagination test comment #7 (Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T16:02:00"))
                .build());

        commentRepository.save(Comment.builder()
                .news(news3)
                .voter(reader1)
                .vote(Comment.VoteType.FAKE)
                .comment("No way this is real")
                .createdAt(LocalDateTime.parse("2025-07-30T15:33:00"))
                .build());

        commentRepository.save(Comment.builder()
                .news(news3)
                .voter(reader2)
                .vote(Comment.VoteType.FAKE)
                .comment("Pretty sure this is satire.")
                .createdAt(LocalDateTime.parse("2025-07-29T15:33:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news3)
                .voter(reader3)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Local news mentioned something like this.")
                .createdAt(LocalDateTime.parse("2025-07-30T15:39:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news3)
                .voter(reader5)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Pagination test comment #2 (Not Fake)")
                .createdAt(LocalDateTime.parse("2025-07-30T15:42:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news3)
                .voter(member1)
                .vote(Comment.VoteType.FAKE)
                .comment("Pagination test comment #3 (Fake)")
                .createdAt(LocalDateTime.parse("2025-07-30T15:46:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news4)
                .voter(member2)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Pagination test comment #4 (Not Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T15:50:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news4)
                .voter(member3)
                .vote(Comment.VoteType.FAKE)
                .comment("Pagination test comment #5 (Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T15:54:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news4)
                .voter(member4)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Pagination test comment #6 (Not Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T15:58:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news4)
                .voter(member5)
                .vote(Comment.VoteType.FAKE)
                .comment("Pagination test comment #7 (Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T16:02:00"))
                .build());

        commentRepository.save(Comment.builder()
                .news(news4)
                .voter(reader1)
                .vote(Comment.VoteType.FAKE)
                .comment("No way this is real")
                .createdAt(LocalDateTime.parse("2025-07-30T15:33:00"))
                .build());

        commentRepository.save(Comment.builder()
                .news(news4)
                .voter(reader2)
                .vote(Comment.VoteType.FAKE)
                .comment("Pretty sure this is satire.")
                .createdAt(LocalDateTime.parse("2025-07-29T15:33:00"))
                .build());

        commentRepository.save(Comment.builder()
                .news(news5)
                .voter(reader2)
                .vote(Comment.VoteType.FAKE)
                .comment("Pretty sure this is satire.")
                .createdAt(LocalDateTime.parse("2025-07-30T15:36:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news5)
                .voter(reader3)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Local news mentioned something like this.")
                .createdAt(LocalDateTime.parse("2025-07-30T15:39:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news5)
                .voter(reader5)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Pagination test comment #2 (Not Fake)")
                .createdAt(LocalDateTime.parse("2025-07-30T15:42:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news5)
                .voter(member1)
                .vote(Comment.VoteType.FAKE)
                .comment("Pagination test comment #3 (Fake)")
                .createdAt(LocalDateTime.parse("2025-07-30T15:46:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news5)
                .voter(member2)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Pagination test comment #4 (Not Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T15:50:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news5)
                .voter(member3)
                .vote(Comment.VoteType.FAKE)
                .comment("Pagination test comment #5 (Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T15:54:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news5)
                .voter(member4)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Pagination test comment #6 (Not Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T15:58:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news5)
                .voter(member5)
                .vote(Comment.VoteType.FAKE)
                .comment("Pagination test comment #7 (Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T16:02:00"))
                .build());

        commentRepository.save(Comment.builder()
                .news(news5)
                .voter(reader1)
                .vote(Comment.VoteType.FAKE)
                .comment("No way this is real")
                .createdAt(LocalDateTime.parse("2025-07-30T15:33:00"))
                .build());

        commentRepository.save(Comment.builder()
                .news(news6)
                .voter(reader2)
                .vote(Comment.VoteType.FAKE)
                .comment("Pretty sure this is satire.")
                .createdAt(LocalDateTime.parse("2025-07-30T15:36:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news6)
                .voter(reader3)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Local news mentioned something like this.")
                .createdAt(LocalDateTime.parse("2025-07-30T15:39:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news6)
                .voter(reader5)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Pagination test comment #2 (Not Fake)")
                .createdAt(LocalDateTime.parse("2025-07-30T15:42:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news6)
                .voter(member1)
                .vote(Comment.VoteType.FAKE)
                .comment("Pagination test comment #3 (Fake)")
                .createdAt(LocalDateTime.parse("2025-07-30T15:46:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news6)
                .voter(member2)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Pagination test comment #4 (Not Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T15:50:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news6)
                .voter(member3)
                .vote(Comment.VoteType.FAKE)
                .comment("Pagination test comment #5 (Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T15:54:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news7)
                .voter(member4)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Pagination test comment #6 (Not Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T15:58:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news7)
                .voter(member5)
                .vote(Comment.VoteType.FAKE)
                .comment("Pagination test comment #7 (Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T16:02:00"))
                .build());

        commentRepository.save(Comment.builder()
                .news(news7)
                .voter(reader1)
                .vote(Comment.VoteType.FAKE)
                .comment("No way this is real")
                .createdAt(LocalDateTime.parse("2025-07-30T15:33:00"))
                .build());

        commentRepository.save(Comment.builder()
                .news(news7)
                .voter(reader2)
                .vote(Comment.VoteType.FAKE)
                .comment("Pretty sure this is satire.")
                .createdAt(LocalDateTime.parse("2025-07-29T15:33:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news7)
                .voter(reader3)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Local news mentioned something like this.")
                .createdAt(LocalDateTime.parse("2025-07-30T15:39:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news7)
                .voter(reader5)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Pagination test comment #2 (Not Fake)")
                .createdAt(LocalDateTime.parse("2025-07-30T15:42:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news7)
                .voter(member1)
                .vote(Comment.VoteType.FAKE)
                .comment("Pagination test comment #3 (Fake)")
                .createdAt(LocalDateTime.parse("2025-07-30T15:46:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news8)
                .voter(member2)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Pagination test comment #4 (Not Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T15:50:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news8)
                .voter(member3)
                .vote(Comment.VoteType.FAKE)
                .comment("Pagination test comment #5 (Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T15:54:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news8)
                .voter(member4)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Pagination test comment #6 (Not Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T15:58:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news8)
                .voter(member5)
                .vote(Comment.VoteType.FAKE)
                .comment("Pagination test comment #7 (Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T16:02:00"))
                .build());

        commentRepository.save(Comment.builder()
                .news(news8)
                .voter(reader1)
                .vote(Comment.VoteType.FAKE)
                .comment("No way this is real")
                .createdAt(LocalDateTime.parse("2025-07-30T15:33:00"))
                .build());

        commentRepository.save(Comment.builder()
                .news(news8)
                .voter(reader2)
                .vote(Comment.VoteType.FAKE)
                .comment("Pretty sure this is satire.")
                .createdAt(LocalDateTime.parse("2025-07-29T15:33:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news8)
                .voter(reader3)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Local news mentioned something like this.")
                .createdAt(LocalDateTime.parse("2025-07-30T15:39:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news9)
                .voter(reader5)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Pagination test comment #2 (Not Fake)")
                .createdAt(LocalDateTime.parse("2025-07-30T15:42:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news9)
                .voter(member1)
                .vote(Comment.VoteType.FAKE)
                .comment("Pagination test comment #3 (Fake)")
                .createdAt(LocalDateTime.parse("2025-07-30T15:46:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news9)
                .voter(member2)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Pagination test comment #4 (Not Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T15:50:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news9)
                .voter(member3)
                .vote(Comment.VoteType.FAKE)
                .comment("Pagination test comment #5 (Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T15:54:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news9)
                .voter(member4)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Pagination test comment #6 (Not Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T15:58:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news10)
                .voter(member5)
                .vote(Comment.VoteType.FAKE)
                .comment("Pagination test comment #7 (Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T16:02:00"))
                .build());

        commentRepository.save(Comment.builder()
                .news(news10)
                .voter(reader1)
                .vote(Comment.VoteType.FAKE)
                .comment("No way this is real")
                .createdAt(LocalDateTime.parse("2025-07-30T15:33:00"))
                .build());

        commentRepository.save(Comment.builder()
                .news(news10)
                .voter(reader5)
                .vote(Comment.VoteType.FAKE)
                .comment("Pretty sure this is satire.")
                .createdAt(LocalDateTime.parse("2025-07-29T15:33:00"))
                .build());

        commentRepository.save(Comment.builder()
                .news(news10)
                .voter(reader2)
                .vote(Comment.VoteType.FAKE)
                .comment("Pretty sure this is satire.")
                .createdAt(LocalDateTime.parse("2025-07-30T15:36:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news10)
                .voter(reader3)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Local news mentioned something like this.")
                .createdAt(LocalDateTime.parse("2025-07-30T15:39:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news11)
                .voter(reader5)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Pagination test comment #2 (Not Fake)")
                .createdAt(LocalDateTime.parse("2025-07-30T15:42:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news11)
                .voter(member1)
                .vote(Comment.VoteType.FAKE)
                .comment("Pagination test comment #3 (Fake)")
                .createdAt(LocalDateTime.parse("2025-07-30T15:46:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news11)
                .voter(member2)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Pagination test comment #4 (Not Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T15:50:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news11)
                .voter(member3)
                .vote(Comment.VoteType.FAKE)
                .comment("Pagination test comment #5 (Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T15:54:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news11)
                .voter(member4)
                .vote(Comment.VoteType.NOT_FAKE)
                .comment("Pagination test comment #6 (Not Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T15:58:00"))
                .build());
        commentRepository.save(Comment.builder()
                .news(news11)
                .voter(member5)
                .vote(Comment.VoteType.FAKE)
                .comment("Pagination test comment #7 (Fake).")
                .createdAt(LocalDateTime.parse("2025-07-30T16:02:00"))
                .build());

    }





}
