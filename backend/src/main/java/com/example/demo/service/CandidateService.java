package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Candidate;
import com.example.demo.repository.CandidateRepository;

import java.util.List;

@Service
public class CandidateService {

    @Autowired
    private CandidateRepository repo;

    public Candidate addCandidate(Candidate c) {
        return repo.save(c);
    }

    public List<Candidate> getCandidates(Long electionId) {
        return repo.findByElectionId(electionId);
    }
}