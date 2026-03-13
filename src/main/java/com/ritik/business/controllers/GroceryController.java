package com.ritik.business.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GroceryController {
    @GetMapping("/grocerylist")
    public String showGrocerylist() {
        return "grocerylist"; // Corresponds to grocerylist.html in templates (if using Thymeleaf)
    }
}
