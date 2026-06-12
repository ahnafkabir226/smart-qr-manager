package com.ahnaf.smartqrmanager.controller;

import com.ahnaf.smartqrmanager.entity.User;
import com.ahnaf.smartqrmanager.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userService.registerUser(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {
    return userService.loginUser(user.getUsername(), user.getPassword());
}





}