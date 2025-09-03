package com.wondeveloper.common.mapper;

import com.wondeveloper.common.dto.SheetCreatedDto;
import com.wondeveloper.common.dto.SheetEvent;
import com.wondeveloper.common.dto.SheetUpdatedDto;
import com.wondeveloper.common.dto.UserDto;

import java.time.Instant;

public class SheetEventMapper {

    public static SheetEvent.SheetCreatedEvent toSheetCreatedEvent(SheetCreatedDto sheetCreatedDto){
        UserDto userDto = UserDto.builder().isAdmin(true).name(sheetCreatedDto.userName()).build();
        return SheetEvent.SheetCreatedEvent.builder()
                .sheetName(sheetCreatedDto.sheetName())
                .createdAt(Instant.now())
                .userDto(userDto).build();
    }

    public static SheetEvent.SheetUpdatedEvent toSheetUpdatedEvent(SheetUpdatedDto sheetUpdatedDto){
        UserDto userDto = UserDto.builder().isAdmin(true).name(sheetUpdatedDto.userName()).build();
        return SheetEvent.SheetUpdatedEvent.builder()
                .sheetName(sheetUpdatedDto.sheetName())
                .createdAt(Instant.now())
                .build();
    }
}
