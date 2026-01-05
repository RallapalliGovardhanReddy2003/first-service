package com.example.first_service.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employee")
public class FirstController {

    @GetMapping("/message")
    public String test() {
        return "Hello i am calling in First Service";
    }
}
