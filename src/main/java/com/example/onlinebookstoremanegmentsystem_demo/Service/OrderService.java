package com.example.onlinebookstoremanegmentsystem_demo.Service;


import java.time.LocalDateTime;
import java.util.List;

import org.apache.catalina.User;
import org.springframework.stereotype.Service;

import com.example.onlinebookstoremanegmentsystem_demo.Model.Cart;
import com.example.onlinebookstoremanegmentsystem_demo.Model.Order;
import com.example.onlinebookstoremanegmentsystem_demo.Repository.CartRepository;
import com.example.onlinebookstoremanegmentsystem_demo.Repository.OrderRepository;
import com.example.onlinebookstoremanegmentsystem_demo.Repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepo;
    private final UserRepository userRepo;
    private final CartRepository cartRepo;

    public Order placeOrder(Long userId) {

        User user = userRepo.findById(userId).orElseThrow();
        List<Cart> cartItems = cartRepo.findByUserId(userId);

        double total = cartItems.stream()
                .mapToDouble(c -> c.getBook().getPrice() * c.getQuantity())
                .sum();

        Order order = new Order();
        order.setUser(user);
        order.setTotalAmount(total);
        order.setOrderDate(LocalDateTime.now());

        cartRepo.deleteAll(cartItems);

        return orderRepo.save(order);
    }

    public List<Order> getOrders(Long userId) {
        return orderRepo.findByUserId(userId);
    }
}