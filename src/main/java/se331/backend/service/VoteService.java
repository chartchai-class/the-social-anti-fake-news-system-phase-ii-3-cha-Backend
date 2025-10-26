package se331.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import se331.backend.entity.News;
import se331.backend.security.user.User;
import se331.backend.entity.Vote;
import se331.backend.repository.NewsRepository;
import se331.backend.repository.VoteRepository;

@Service
@RequiredArgsConstructor
public class VoteService {
    final VoteRepository voteRepository;
    final NewsRepository newsRepository;

    public Vote vote(Long newsId, Long userId, Vote.VoteType type) {
        News news = newsRepository.findById(newsId).orElseThrow();
        Vote vote = voteRepository.findByUserIdAndNewsId(userId, newsId)
                .orElse(Vote.builder().news(news).user(User.builder().id(userId).build()).build());
        vote.setVoteType(type);
        voteRepository.save(vote);

        // อัปเดตคะแนนรวม
        news.setVotesFake(voteRepository.countByNewsIdAndVoteType(newsId, Vote.VoteType.FAKE));
        news.setVotesNotFake(voteRepository.countByNewsIdAndVoteType(newsId, Vote.VoteType.NOT_FAKE));
        newsRepository.save(news);
        return vote;
    }
}

