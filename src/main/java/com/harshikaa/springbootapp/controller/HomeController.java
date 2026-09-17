package com.harshikaa.springbootapp.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController 
@RequestMapping("/")

public class HomeController {
    @GetMapping("hello")
    public String hello() {
        return "Hello World";
    }
    @PostMapping("create")
    public String create(@RequestBody String payload) {
        return payload+" created successfully";
    }
   @DeleteMapping ("delete/{id}")
    public String delete(@PathVariable  String id) {
        return "Deleted"+" "+ id;
    }
    
}
