package com.example.demo.controller; // Matches your folder structure

import org.springframework.stereotype.Controller; // Fixes red @Controller
import org.springframework.web.bind.annotation.GetMapping; // Fixes red @GetMapping

@Controller
public class ViewController {

    // This handles the verification that the app starts at the login page
    @GetMapping("/")
    public String index() {
        return "redirect:/login.html"; // Sends you to the login screen automatically
    }
}