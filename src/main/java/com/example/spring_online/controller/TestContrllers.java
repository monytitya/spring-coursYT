package com.example.spring_online.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({ "/hello", "/test", "message" })
public class TestContrllers {
    @GetMapping()
    public String getHelloworld() {
        return "Hello world";
    };

    @GetMapping("/test")
    public String getTest() {
        return "Hello world Test";
    };

    @GetMapping("/message")
    public String getmessage() {
        return "Hello world message";
    };

}
