package com.example.profileDemo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/demo")
public class DemoController {

    @Value("${app.welcome.message}")
    private String message;
    @Value("${app.welcome.code}")
    private int code;
    


    @GetMapping
    public ResponseEntity<String> getMessage(){
        return ResponseEntity.ok(message+":"+code);
    }
} 
