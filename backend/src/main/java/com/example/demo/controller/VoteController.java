package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Vote;
import com.example.demo.service.VoteService;

@Controller
public class VoteController {

    @Autowired
    private VoteService voteService;

    @PostMapping("/voteCandidate")
    public String voteCandidate(
            @RequestParam String candidateName,
            @RequestParam String username,
            Model model) {

        String result =
                voteService.saveVote(
                        username,
                        candidateName
                );

        if(result.equals("ALREADY_VOTED")) {

            model.addAttribute(
                    "message",
                    "❌ You already voted!"
            );

        } else {

            model.addAttribute(
                    "message",
                    "✅ Vote Successfully Casted for "
                    + candidateName
            );
        }

        return "result";
    }

    @GetMapping("/allVotes")
    public String allVotes(Model model) {

        List<Vote> votes =
                voteService.getAllVotes();

        model.addAttribute("votes", votes);

        return "result";
    }
}