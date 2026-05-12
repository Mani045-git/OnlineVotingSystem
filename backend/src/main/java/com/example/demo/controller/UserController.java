package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;

import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.List;
@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService service;

    @Autowired
    private PasswordEncoder passwordEncoder;
    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {
    	return service.saveUser(user);
    }
    @GetMapping("/all")
    public List<User> getAllUsers(){
    	return service.getAllUsers();
    }
   
    // LOGIN API
    @PostMapping("/login")
    public String loginUser(@RequestBody User user) {

        User existingUser = service.findByUsername(user.getUsername());

        if (existingUser == null) {
            return "User not found";
        }

        if (passwordEncoder.matches(user.getPassword(), existingUser.getPassword())) {
            return "Login Success";
        } else {
            return "Invalid Password";
        }
    }
}