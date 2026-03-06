package com.example.onlinebookstoremanegmentsystem_demo.Model;

// import jakarta.persistence.*;
// import lombok.Data;

// import java.awt.print.Book;

// @Entity
// @Data
// public class CartModel {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     @ManyToOne
//     private UserModel user;

//     @ManyToOne
//     private Book book;

//     private int quantity;
// }



import jakarta.persistence.*;

@Entity
public class CartModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private UserModel user;

    @ManyToOne
    private BookModel book;

    private int quantity;

    public CartModel() {}

    public Long getId() {
        return id;
    }

    public UserModel getUser() {
        return user;
    }

    public void setUser(UserModel user) {
        this.user = user;
    }

    public BookModel getBook() {
        return book;
    }

    public void setBook(BookModel book) {
        this.book = book;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}