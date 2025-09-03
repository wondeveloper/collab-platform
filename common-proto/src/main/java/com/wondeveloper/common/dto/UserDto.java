package com.wondeveloper.common.dto;

import lombok.Builder;

@Builder
public record UserDto(String name, boolean isAdmin ) {
    public UserDto {
        isAdmin = false;
        name = "User-" + System.currentTimeMillis();
    }
}
