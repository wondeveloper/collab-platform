package com.wondeveloper.common.dto;

import lombok.Builder;

import java.time.Instant;

@Builder
public record SheetUpdatedDto(String sheetName, String userName,
                              String sheetId, String ownerId,
                              String val, String cellId,
                              Instant timestamp) implements SheetAction{
}