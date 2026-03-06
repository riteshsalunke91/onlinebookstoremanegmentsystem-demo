package com.example.onlinebookstoremanegmentsystem_demo.Service;



import java.awt.print.Book;
import java.util.List;

import org.springframework.stereotype.Service;


import com.example.onlinebookstoremanegmentsystem_demo.Repository.BookRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository repo;

    public Book addBook(Book book) {
        return repo.save(book);
    }

    public List<Book> getAllBooks() {
        return repo.findAll();
    }

    public void deleteBook(Long id) {
        repo.deleteById(id);
    }
}