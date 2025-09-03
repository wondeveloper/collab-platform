package com.wondeveloper.collabservice.dto;

public record UpdateCellRequest(String sheetId, String cellId,
                                String val, String userId) {
}
