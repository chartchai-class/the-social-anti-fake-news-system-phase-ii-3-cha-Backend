package se331.backend.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se331.backend.entity.Vote;
import se331.backend.service.VoteService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/votes")
public class VoteController {
    final VoteService voteService;

    @PostMapping("/{newsId}/{userId}")
    public ResponseEntity<?> vote(@PathVariable Long newsId,
                                  @PathVariable Long userId,
                                  @RequestParam Vote.VoteType type) {
        return ResponseEntity.ok(voteService.vote(newsId, userId, type));
    }
}

