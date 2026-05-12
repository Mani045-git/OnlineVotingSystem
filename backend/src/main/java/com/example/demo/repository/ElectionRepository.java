package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Election;

public interface ElectionRepository extends JpaRepository<Election, Long> {

}