package com.example.onlinebookstoremanegmentsystem_demo.controller;


import java.awt.print.Book;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.onlinebookstoremanegmentsystem_demo.Service.BookService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService service;

    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return service.addBook(book);
    }

    @GetMapping
    public List<Book> getAllBooks()
    {
        return service.getAllBooks();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteBook(id);
    }
}