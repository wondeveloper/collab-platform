package com.wondeveloper.collabservice.mapper;

import com.wondeveloper.common.dto.SheetEvent;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;

import java.time.Instant;

public class EventMapper {

    public static <T extends SheetEvent> Message<T> convertToMessages(T event) {
        return MessageBuilder.withPayload(event)
                .setHeader(KafkaHeaders.KEY, "event-" + Instant.EPOCH)
                .build();
    }

    public static Message<SheetEvent> convertToMessage(SheetEvent event) {
        return switch (event) {
            case SheetEvent.SheetCreatedEvent createdEvent ->
                    MessageBuilder.<SheetEvent>withPayload(createdEvent)
                            .setHeader(KafkaHeaders.KEY, "event-" + Instant.EPOCH)
                            .build();

            case SheetEvent.SheetUpdatedEvent updatedEvent ->
                    MessageBuilder.<SheetEvent>withPayload(updatedEvent)
                            .setHeader(KafkaHeaders.KEY, "event-" + Instant.EPOCH)
                            .build();

            default ->
                    MessageBuilder.withPayload(event).build();
        };
    }
}
