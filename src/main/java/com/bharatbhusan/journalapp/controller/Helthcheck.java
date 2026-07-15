package com.bharatbhusan.journalapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Helthcheck {
    @GetMapping("/helth-check")
    public String check(){
        return "OK";
    }
}
