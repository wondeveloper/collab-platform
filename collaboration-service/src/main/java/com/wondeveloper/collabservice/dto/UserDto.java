package com.wondeveloper.collabservice.dto;

public record UserDto(String name, boolean isAdmin ) {
    public  UserDto {
        isAdmin = false;
        name = "User-" + System.currentTimeMillis();
    }
}
