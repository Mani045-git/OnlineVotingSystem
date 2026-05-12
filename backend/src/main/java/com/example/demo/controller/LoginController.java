package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;

@Controller
public class LoginController {

    @Autowired
    private UserService userService;

    // HOME PAGE
    @GetMapping("/")
    public String home() {
        return "home";
    }

    // LOGIN PAGE
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // REGISTER PAGE
    @GetMapping("/register")
    public String register() {
        return "register";
    }

    // DASHBOARD PAGE
    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("username", "Voter");

        return "dashboard";
    }

    // VOTE PAGE
    @GetMapping("/vote")
    public String votePage(
            @RequestParam(required = false) String username,
            Model model) {

        model.addAttribute("username", username);

        return "vote";
    }

    // ADMIN PAGE
    @GetMapping("/admin")
    public String adminPage() {
        return "admin";
    }

    // RESULT PAGE
    @GetMapping("/result")
    public String resultPage() {
        return "result";
    }

    // REGISTER USER
    @PostMapping("/saveUser")
    public String saveUser(User user, Model model) {

        userService.saveUser(user);

        model.addAttribute("success", "Registration Successful");

        return "login";
    }

    // LOGIN USER
    @PostMapping("/loginUser")
    public String loginUser(
            @RequestParam String username,
            @RequestParam String password,
            Model model) {

        User user = userService.login(username, password);

        if (user != null) {

            model.addAttribute("username", user.getUsername());

            return "redirect:/vote?username=" + user.getUsername();

        } else {

            model.addAttribute("error", "Invalid Username or Password");

            return "login";
        }
    }

}