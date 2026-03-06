package com.example.onlinebookstoremanegmentsystem_demo.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.onlinebookstoremanegmentsystem_demo.Model.CartModel;
import com.example.onlinebookstoremanegmentsystem_demo.Model.OrderModel;
import com.example.onlinebookstoremanegmentsystem_demo.Model.UserModel;
import com.example.onlinebookstoremanegmentsystem_demo.Repository.CartRepository;
import com.example.onlinebookstoremanegmentsystem_demo.Repository.OrderRepository;
import com.example.onlinebookstoremanegmentsystem_demo.Repository.UserRepository;

import lombok.RequiredArgsConstructor;

// import java.time.LocalDateTime;
// import java.util.List;

// import org.springframework.stereotype.Service;

// import com.example.onlinebookstoremanegmentsystem_demo.Model.CartModel;
// import com.example.onlinebookstoremanegmentsystem_demo.Model.OrderModel;
// import com.example.onlinebookstoremanegmentsystem_demo.Model.UserModel;
// import com.example.onlinebookstoremanegmentsystem_demo.Repository.CartRepository;
// import com.example.onlinebookstoremanegmentsystem_demo.Repository.OrderRepository;
// import com.example.onlinebookstoremanegmentsystem_demo.Repository.UserRepository;

// import lombok.RequiredArgsConstructor;

// @Service
// @RequiredArgsConstructor
// public class OrderService {

//     private final OrderRepository orderRepo;
//     private final UserRepository userRepo;
//     private final CartRepository cartRepo;

//     public OrderModel placeOrder(Long userId) {

//         UserModel user = userRepo.findById(userId).orElseThrow();
//         List<CartModel> cartItems = cartRepo.findByUserId(userId);

//         double total = cartItems.stream()
//                 .mapToDouble(c -> c.getBook().getPrice() * c.getQuantity())
//                 .sum();

//         OrderModel order = new OrderModel();
//         order.setUser(user);
//         order.setTotalAmount(total);
//         order.setOrderDate(LocalDateTime.now());

//         cartRepo.deleteAll(cartItems);

//         return orderRepo.save(order);
//     }

//     public List<OrderModel> getOrders(Long userId) {
//         return orderRepo.findByUserId(userId);
//     }
// }


@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepo;
    private final UserRepository userRepo;
    private final CartRepository cartRepo;

    public OrderModel placeOrder(Long userId) {

        UserModel user = userRepo.findById(userId).orElseThrow();

        List<CartModel> cartItems = cartRepo.findByUserId(userId);

        double total = cartItems.stream()
                .mapToDouble(c -> c.getBook().getPrice() * c.getQuantity())
                .sum();

        OrderModel order = new OrderModel();
        order.setUser(user);
        order.setTotalAmount(total);
        order.setOrderDate(LocalDateTime.now());

        cartRepo.deleteAll(cartItems);

        return orderRepo.save(order);
    }

    public List<OrderModel> getOrders(Long userId) {
        return orderRepo.findByUserId(userId);
    }
}