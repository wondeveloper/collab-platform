package com.wondeveloper.common.dto;

import lombok.Builder;

import java.time.Instant;
import java.util.UUID;

public sealed interface SheetEvent extends DomainEvent, Event{

    @Builder
    record SheetCreatedEvent(String sheetName,
                             Instant createdAt,
                             UserDto userDto) implements SheetEvent {
    }

    @Builder
    record SheetUpdatedEvent(UUID sheetId,
                             String sheetName,
                             String cellId,
                             String val,
                             Instant createdAt) implements SheetEvent {
    }
//    @Builder
//    record SheetDeletedEvent(UUID sheetId,
//                             String sheetName,
//                             Instant createdAt) implements SheetEvent {
//    }
}
