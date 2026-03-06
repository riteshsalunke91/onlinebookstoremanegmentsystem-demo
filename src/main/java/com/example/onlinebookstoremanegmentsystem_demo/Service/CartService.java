package com.example.onlinebookstoremanegmentsystem_demo.Service;



import java.awt.print.Book;
import java.util.List;

import com.example.onlinebookstoremanegmentsystem_demo.Model.BookModel;
import org.springframework.stereotype.Service;


import com.example.onlinebookstoremanegmentsystem_demo.Model.CartModel;
import com.example.onlinebookstoremanegmentsystem_demo.Model.UserModel;
import com.example.onlinebookstoremanegmentsystem_demo.Repository.BookRepository;
import com.example.onlinebookstoremanegmentsystem_demo.Repository.CartRepository;
import com.example.onlinebookstoremanegmentsystem_demo.Repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepo;
    private final UserRepository userRepo;
    private final BookRepository bookRepo;

    public CartModel addToCart(Long userId, Long bookId, int quantity) {

        UserModel user = userRepo.findById(userId).orElseThrow();
        Book book = bookRepo.findById(bookId).orElseThrow();

        CartModel cart = new CartModel();
        cart.setUser(user);
        cart.setBook(new BookModel());
        cart.setQuantity(quantity);

        return cartRepo.save(cart);
    }

    public List<CartModel> getUserCart(Long userId) {
        return cartRepo.findByUserId(userId);
    }

    public void removeFromCart(Long id) {
        cartRepo.deleteById(id);
    }
}