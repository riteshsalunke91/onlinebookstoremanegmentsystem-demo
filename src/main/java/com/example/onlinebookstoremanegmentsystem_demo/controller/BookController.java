package com.example.onlinebookstoremanegmentsystem_demo.controller;

//
//import java.util.List;
//
//import org.springframework.web.bind.annotation.*;
//
//import com.example.onlinebookstoremanegmentsystem_demo.Service.BookService;
//import com.example.onlinebookstoremanegmentsystem_demo.Model.BookModel;
//
//import lombok.RequiredArgsConstructor;
//
//@RestController
//@RequestMapping("/books")
//@RequiredArgsConstructor
//public class BookController {
//
//    private final BookService service;
//
//    @PostMapping
//    public BookModel addBook(@RequestBody BookModel book) {
//        return service.addBook(book);
//    }
//
//    @GetMapping
//    public List<BookModel> getAllBooks() {
//        return service.getAllBooks();
//    }
//
//
//
//
//
//    @DeleteMapping("/{id}")
//    public void delete(@PathVariable Long id) {
//        service.deleteBook(id);
//    }
// }


import com.example.onlinebookstoremanegmentsystem_demo.Model.BookModel;
import com.example.onlinebookstoremanegmentsystem_demo.Service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService service;

    @PostMapping
    public BookModel addBook(@RequestBody BookModel book) {
        return service.addBook(book);
    }

    @GetMapping
    public List<BookModel> getAllBooks() {
        return service.getAllBooks();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteBook(id);
    }
}