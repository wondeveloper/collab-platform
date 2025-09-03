package com.wondeveloper.collabservice.dto;

import java.time.LocalDateTime;

public record CreateSheetResponse(String sheetId, LocalDateTime createAt, String sheetName, UserDto user) {
}
