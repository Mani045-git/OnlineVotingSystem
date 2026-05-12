package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Vote;

public interface VoteRepository
        extends JpaRepository<Vote, Long> {

    boolean existsByUsername(String username);

}