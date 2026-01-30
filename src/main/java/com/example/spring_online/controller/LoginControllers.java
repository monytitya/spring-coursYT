package com.example.spring_online.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.spring_online.model.request.RequestModel;
import com.example.spring_online.model.response.ResponseModel;

@RestController
@RequestMapping("/auth")
public class LoginControllers {

    @PostMapping(value = "/login")
    public ResponseEntity<ResponseModel> login(@RequestBody RequestModel RequestModel) {
        ResponseModel response = new ResponseModel();
        response.username = response.username;
        return ResponseEntity.ok(response);
    }
}
