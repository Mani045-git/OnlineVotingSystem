package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Vote;
import com.example.demo.repository.VoteRepository;

@Service
public class VoteService {

    @Autowired
    private VoteRepository repo;

    // SAVE VOTE
    public String saveVote(
            String username,
            String candidateName) {

        // CHECK ALREADY VOTED

        boolean alreadyVoted =
                repo.existsByUsername(username);

        if(alreadyVoted) {
            return "ALREADY_VOTED";
        }

        Vote vote = new Vote();

        vote.setUsername(username);
        vote.setCandidateName(candidateName);

        repo.save(vote);

        return "SUCCESS";
    }

    // GET ALL VOTES

    public List<Vote> getAllVotes() {
        return repo.findAll();
    }
}