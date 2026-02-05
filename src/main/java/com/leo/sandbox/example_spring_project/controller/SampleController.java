package com.leo.sandbox.example_spring_project.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
public class SampleController {
    
    @GetMapping("/sample")
    public ResponseEntity<String> getMethodName() {
        return ResponseEntity.ok("{\"response:\" \"Okie-dokie\"}");
    }
    

}
