package com.ExpenseTracker.expense_tracker.controller;
import com.ExpenseTracker.expense_tracker.dto.UserResponseDto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ExpenseTracker.expense_tracker.entity.User;
import com.ExpenseTracker.expense_tracker.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public UserResponseDto register(@RequestBody User user) {
        User savedUser= userService.register(user);

        return new UserResponseDto(
                savedUser.getEmail(),
                savedUser.getId(),
                savedUser.getName()
                );
    }
}
