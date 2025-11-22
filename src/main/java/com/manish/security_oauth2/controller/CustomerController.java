package com.manish.security_oauth2.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @GetMapping
    public String getAllCustomers() {
        return "List of all customers";
    }

    // Handles GET requests to /api/products/{id}
    @GetMapping("/{id}")
    public String getProductById(@PathVariable Long id) {
        return "Details for customers with ID: " + id;
    }

    // Handles GET requests to /api/products/search?name=someName
    @GetMapping("/search")
    public String searchProductsByName(@RequestParam String name) {
        return "Searching for customers with name: " + name;
    }
}
