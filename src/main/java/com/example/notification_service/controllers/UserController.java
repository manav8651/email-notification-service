package com.example.notification_service.controllers;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.notification_service.model.UserDto;
import com.example.notification_service.model.UserRequestDto;
import com.example.notification_service.services.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    
    @PostMapping("/register")
    public ResponseEntity<UserDto> RegisterUser(@RequestBody UserRequestDto user) {
        UserDto createdUser = userService.saveUser(user);
        return ResponseEntity.status(HttpStatusCode.valueOf(201)).body(createdUser);
    }
}