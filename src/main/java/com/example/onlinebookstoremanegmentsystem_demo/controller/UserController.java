package com.example.onlinebookstoremanegmentsystem_demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.onlinebookstoremanegmentsystem_demo.Model.UserModel;
import com.example.onlinebookstoremanegmentsystem_demo.Repository.UserRepository;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository repo;

    @GetMapping
    public List<UserModel> getAllUsers() {
        return repo.findAll();
    }
}