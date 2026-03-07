package com.example.onlinebookstoremanegmentsystem_demo.Service;




import java.util.List;

import com.example.onlinebookstoremanegmentsystem_demo.Model.BookModel;
import org.springframework.stereotype.Service;

import com.example.onlinebookstoremanegmentsystem_demo.Repository.BookRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository repo;

    public BookModel addBook(BookModel book) {
        return repo.save(book);
    }

    public List<BookModel> getAllBooks() {
        return repo.findAll();
    }

    public void deleteBook(Long id) {
        repo.deleteById(id);
    }
}