package com.ExpenseTracker.expense_tracker.dto;

public class UserResponseDto {

    private Long id;
    private String name;
    private String email;

    public UserResponseDto(String email, Long id, String name) {
        this.email = email;
        this.id=id;
        this.name = name;

    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
