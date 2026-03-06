package com.example.onlinebookstoremanegmentsystem_demo.controller;



import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.onlinebookstoremanegmentsystem_demo.Model.OrderModel;
import com.example.onlinebookstoremanegmentsystem_demo.Service.OrderService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService service;

    @PostMapping("/place/{userId}")
    public OrderModel placeOrder(@PathVariable Long userId) {
        return service.placeOrder(userId);
    }

    @GetMapping("/{userId}")
    public List<OrderModel> getOrders(@PathVariable Long userId) {
        return service.getOrders(userId);
    }
}