package com.example.onlinebookstoremanegmentsystem_demo.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.SecurityProperties.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/registeruser")
    public String registerUser(User user) {
        userService.saveUser(user);
        return "redirect:/login";
    }

    @PostMapping("/loginuser")
    public String loginUser(
            @RequestParam String email,
            @RequestParam String password,
            Model model) {

        User user = userService.login(email, password);

        if (user != null) {
            model.addAttribute("user", user);
            return "book";
        }

        model.addAttribute("error", "Invalid credentials");
        return "login";
    }
}

