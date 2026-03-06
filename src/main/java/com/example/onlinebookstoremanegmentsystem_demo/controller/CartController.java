package com.example.onlinebookstoremanegmentsystem_demo.controller;


import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.onlinebookstoremanegmentsystem_demo.Model.CartModel;
import com.example.onlinebookstoremanegmentsystem_demo.Service.CartService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService service;

    @PostMapping("/add")
    public CartModel addToCart(@RequestParam Long userId,
                          @RequestParam Long bookId,
                          @RequestParam int quantity) {
        return service.addToCart(userId, bookId, quantity);
    }

    @GetMapping("/{userId}")
    public List<CartModel> getCart(@PathVariable Long userId) {
        return service.getUserCart(userId);
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable Long id) {
        service.removeFromCart(id);
    }
}