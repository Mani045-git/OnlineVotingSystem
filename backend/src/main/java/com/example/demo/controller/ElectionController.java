package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Election;
import com.example.demo.service.ElectionService;

import java.util.List;

@RestController
@RequestMapping("/elections")
public class ElectionController {

    @Autowired
    private ElectionService electionService;

    @PostMapping("/create")
    public Election createElection(@RequestBody Election election) {
        return electionService.createElection(election);
    }

    @GetMapping("/all")
    public List<Election> getAllElections() {
        return electionService.getAllElections();
    }
}