package com.harshikaa.springbootapp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.harshikaa.springbootapp.model.user;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping("/{userId}")
    public user getById(@PathVariable String userId) {
        return new user("123", "harshikaa", "S", "harshi@gmail.com");
    }
    @GetMapping("")
    public List<user> getAll() {
        List<user> users = List.of(
            new user("123", "harshikaa", "S", "harshi@gmail.com")
        );
        return users;
    }
    @PostMapping("")
    public user create(@RequestBody user user) {
        return user;
    }
    
    
    
      

    

}