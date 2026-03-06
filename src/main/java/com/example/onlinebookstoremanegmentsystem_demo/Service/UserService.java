package com.example.onlinebookstoremanegmentsystem_demo.Service;



import java.util.List;

import org.springframework.stereotype.Service;

import com.example.onlinebookstoremanegmentsystem_demo.Model.UserModel;
import com.example.onlinebookstoremanegmentsystem_demo.Repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repo;

    public UserModel register(UserModel user) {
        return repo.save(user);
    }

    public List<UserModel> getAllUsers() {
        return repo.findAll();
    }
}