package se331.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se331.backend.entity.Vote;

import java.util.Optional;

public interface VoteRepository extends JpaRepository<Vote, Long> {
    Long countByNewsIdAndVoteType(Long newsId, Vote.VoteType voteType);
    Optional<Vote> findByUserIdAndNewsId(Long userId, Long newsId);
}
