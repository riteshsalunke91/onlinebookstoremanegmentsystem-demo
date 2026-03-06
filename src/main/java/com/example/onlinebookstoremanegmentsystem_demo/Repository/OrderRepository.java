package com.example.onlinebookstoremanegmentsystem_demo.Repository;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.onlinebookstoremanegmentsystem_demo.Model.OrderModel;

public interface OrderRepository extends JpaRepository<OrderModel, Long> {

    List<OrderModel> findByUserId(Long userId);

}