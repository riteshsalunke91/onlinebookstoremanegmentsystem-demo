package com.example.onlinebookstoremanegmentsystem_demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.onlinebookstoremanegmentsystem_demo.Model.Cart;

public interface CartRepository extends JpaRepository<Cart, Long> {
    List<Cart> findByUserId(Long userId);
}