package com.example.onlinebookstoremanegmentsystem_demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.onlinebookstoremanegmentsystem_demo.Model.User;
import com.example.onlinebookstoremanegmentsystem_demo.Repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repo;

    public User register(User user) {
        return repo.save(user);
    }

    public List<User> getAllUsers() {
        return repo.findAll();
    }
}