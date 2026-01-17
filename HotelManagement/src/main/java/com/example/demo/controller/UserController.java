package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.dto.UpdateUserRequest;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    //login
    @PostMapping("/login")
    public User login(@RequestBody LoginRequest request) {
        return service.login(request);
    }

    //register
    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest request) {
        return service.register(request);
    }

    //get all users(admin)
    @GetMapping
    public List<User> getAllUsers() {
        return service.getAllUsers();
    }

    //get user by id
    @GetMapping("/{userId}")
    public User getUserById(@PathVariable Long userId) {
        return service.getUserById(userId);
    }

    //upadte user details
    @PutMapping("/{userId}")
    public User updateUser(
            @PathVariable Long userId,
            @RequestBody UpdateUserRequest request) {
        return service.updateUser(userId, request);
    }

    //deactivate user
    @PutMapping("/{userId}/deactivate")
    public User deactivateUser(@PathVariable Long userId) {
        return service.deactivateUser(userId);
    }
}
