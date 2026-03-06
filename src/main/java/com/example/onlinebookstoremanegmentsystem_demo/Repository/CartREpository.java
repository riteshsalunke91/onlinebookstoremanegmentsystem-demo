package com.example.onlinebookstoremanegmentsystem_demo.Repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.onlinebookstoremanegmentsystem_demo.Model.CartModel;

public interface CartRepository extends JpaRepository<CartModel, Long> {

    List<CartModel> findByUserId(Long userId);

}