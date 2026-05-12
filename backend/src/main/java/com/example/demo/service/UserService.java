package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Register User
    public User saveUser(User user) {

        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        return repo.save(user);
    }

    // Get All Users
    public List<User> getAllUsers() {
        return repo.findAll();
    }

    // Find User By Username
    public User findByUsername(String username) {

        return repo.findByUsername(username)
                .orElse(null);
    }

    // Login Check
    public User login(String username, String password) {

        User user = repo.findByUsername(username)
                .orElse(null);

        if (user != null &&
                passwordEncoder.matches(password, user.getPassword())) {

            return user;
        }

        return null;
    }
}