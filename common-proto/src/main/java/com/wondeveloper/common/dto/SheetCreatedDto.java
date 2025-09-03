package com.wondeveloper.common.dto;


import lombok.Builder;

import java.time.Instant;

@Builder
public record SheetCreatedDto(String sheetName, String userName,
                              String sheetId, String ownerId,
                              Instant timestamp) implements SheetAction{
}
