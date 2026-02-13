package com.example.onlinebookstoremanegmentsystem_demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.onlinebookstoremanegmentsystem_demo.Model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);
}