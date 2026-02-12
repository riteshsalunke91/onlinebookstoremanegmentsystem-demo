package com.example.onlinebookstoremanegmentsystem_demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequestMapping("/admin")
public class AdminController {


    @Autowired

    private BookService  bookService;


    @Autowired

    private OrederService orderservice ;


    @GetMapping("Dashboard")
    public String Dashboard(Model model) {
        model.addAllAttributes("books", bookService.getallbooks());
        model.addAllAttributes("order", orderservice. getallorders());

        return "admin/dashboard";
    }
    

    
    
}
