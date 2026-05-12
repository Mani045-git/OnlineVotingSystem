package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Candidate;
import com.example.demo.service.CandidateService;

import java.util.List;

@RestController
@RequestMapping("/candidates")
public class CandidateController {

    @Autowired
    private CandidateService service;

    @PostMapping("/add")
    public Candidate add(@RequestBody Candidate c) {
        return service.addCandidate(c);
    }

    @GetMapping("/by-election/{id}")
    public List<Candidate> getByElection(@PathVariable Long id) {
        return service.getCandidates(id);
    }
}