package com.wondeveloper.collabservice.mapper;

import com.common.proto.CreateSheetRequest;
import com.common.proto.Event;
import com.common.proto.UpdateCellRequest;
import com.common.proto.UpdateEvent;
import com.wondeveloper.common.dto.SheetAction;
import com.wondeveloper.common.dto.SheetCreatedDto;
import com.wondeveloper.common.dto.SheetUpdatedDto;

public class EntityMapper {

    public static SheetCreatedDto ToSheetCreatedDto(CreateSheetRequest createSheetRequest, String sheetId, String ownerId){
        return SheetCreatedDto.builder().sheetName(createSheetRequest.getSheetName())
                .sheetId(sheetId)
                .ownerId(ownerId)
                .userName(createSheetRequest.getUserId()).build();
    }

    public static SheetUpdatedDto ToSheetUpdatedDto(UpdateCellRequest updateCellRequest, String sheetId, String ownerId){
        return SheetUpdatedDto.builder()
                .sheetId(sheetId)
                .ownerId(ownerId)
                .userName(updateCellRequest.getUserId()).build();
    }

    public static UpdateEvent toUpdateEvent(SheetCreatedDto sheetCreatedDto){
        return UpdateEvent.newBuilder().setSheetId(sheetCreatedDto.sheetId())
                .setUserId(sheetCreatedDto.ownerId())
                .setTimestamp(sheetCreatedDto.timestamp().toEpochMilli())
                .setEvent(Event.CREATED)
                .build();
    }
}
