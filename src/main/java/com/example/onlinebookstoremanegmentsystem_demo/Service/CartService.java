package com.example.onlinebookstoremanegmentsystem_demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.onlinebookstoremanegmentsystem_demo.Model.Cart;
import com.example.onlinebookstoremanegmentsystem_demo.Model.User;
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

    public Cart addToCart(Long userId, Long bookId, int quantity) {

        User user = userRepo.findById(userId).orElseThrow();
        Book book = bookRepo.findById(bookId).orElseThrow();

        Cart cart = new Cart();
        cart.setUser(user);
        cart.setBook(book);
        cart.setQuantity(quantity);

        return cartRepo.save(cart);
    }

    public List<Cart> getUserCart(Long userId) {
        return cartRepo.findByUserId(userId);
    }

    public void removeFromCart(Long id) {
        cartRepo.deleteById(id);
    }
}