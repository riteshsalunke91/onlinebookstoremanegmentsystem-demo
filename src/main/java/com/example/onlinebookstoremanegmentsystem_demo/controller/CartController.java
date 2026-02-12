package com.example.onlinebookstoremanegmentsystem_demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;



@Controller
@RequestMapping("/cart")

public class CartController {

    @Autowired

    private CartService  cartService;

@GetMapping("/add/{BookId}")
public String addTocart(@PathVariable int BookId) {
    cartService. addTocart(BookId)
    return "book";
}

    @GetMapping("viewcart")
    public String viewcart(Model model){
     model.addAllAttributes("cartitems", cartService. getallitems() );
     return "cart";
    }
}
