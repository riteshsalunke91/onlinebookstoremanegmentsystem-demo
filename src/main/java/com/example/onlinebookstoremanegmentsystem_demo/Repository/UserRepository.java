package com.example.onlinebookstoremanegmentsystem_demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.onlinebookstoremanegmentsystem_demo.Model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}