package com.pharmacy.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TestController {

    @GetMapping("/test-products")
    public String testProducts() {
        System.out.println("=== Testing products template ===");
        return "produits/list"; // Directly return the template name
    }
}