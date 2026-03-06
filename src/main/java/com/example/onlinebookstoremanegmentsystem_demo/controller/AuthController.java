package com.example.onlinebookstoremanegmentsystem_demo.controller;


import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.onlinebookstoremanegmentsystem_demo.Model.UserModel;
import com.example.onlinebookstoremanegmentsystem_demo.Service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService service;

    @PostMapping("/register")
    public UserModel register(@RequestBody UserModel user) {
        return service.register(user);
    }

    @GetMapping("/users")
    public List<UserModel> getAllUsers() {
        return service.getAllUsers();
    }
}