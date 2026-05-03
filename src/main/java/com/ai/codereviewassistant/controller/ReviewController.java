package com.ai.codereviewassistant.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ReviewController {

    @GetMapping("/test")
    public String test() {
        return "Backend is working 🚀";
    }
}
