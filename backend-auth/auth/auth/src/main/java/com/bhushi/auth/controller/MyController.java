package com.bhushi.auth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/settings")
public class MyController {

    @GetMapping("/")
    public String getMessage(){
        System.out.println("Inside AuthController -> getMessage()");
        return "Welcome to spring security!";
    }
}
