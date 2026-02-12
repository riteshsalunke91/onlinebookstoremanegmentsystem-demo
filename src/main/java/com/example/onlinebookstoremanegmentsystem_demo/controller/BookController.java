package com.example.onlinebookstoremanegmentsystem_demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping("/viewbook")
    public String viewBook(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "book";
    }

    @PostMapping("/addbook")
    public String addBook(Book book) {
        bookService.saveBook(book);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable int id) {
        bookService.deleteBook(id);
        return "redirect:/admin/dashboard";
    }
}
