package com.wondeveloper.collabservice.config;

import com.wondeveloper.collabservice.mapper.EventMapper;
import com.wondeveloper.common.dto.SheetEvent;
import com.wondeveloper.common.dto.SheetUpdatedDto;
import com.wondeveloper.common.mapper.SheetEventMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;

import java.time.Duration;
import java.time.Instant;
import java.util.function.Supplier;

@Configuration
@Slf4j
public class UpdateEventProducer {

    private final Sinks.Many<SheetEvent.SheetUpdatedEvent> sinks = Sinks.many().multicast().onBackpressureBuffer();
    private final Flux<SheetEvent.SheetUpdatedEvent> flux = sinks.asFlux();

    @Bean
    public Supplier<Flux<Message<SheetEvent>>> updateProducer(){
        return () -> this.flux
                .doOnNext(p -> log.info("Event emitting : {}", p))
                .map(EventMapper::convertToMessage) // automatically infers correct subtype
                .doOnNext(p -> log.info("Event emitted: {}", p));
    }

    private Message<?> convertToMessage(SheetEvent event) {
        return switch (event) {
            case SheetEvent.SheetCreatedEvent createdEvent ->
                    MessageBuilder.withPayload(createdEvent)
                            .setHeader(KafkaHeaders.KEY, "event-" + Instant.EPOCH)
                            .build();

            case SheetEvent.SheetUpdatedEvent updatedEvent ->
                    MessageBuilder.withPayload(updatedEvent)
                            .setHeader(KafkaHeaders.KEY, "event-" + Instant.EPOCH)
                            .build();
        };

    }
    public void emitEvents(SheetUpdatedDto sheetUpdatedDto){
        SheetEvent.SheetUpdatedEvent updateEvent = SheetEventMapper.toSheetUpdatedEvent(sheetUpdatedDto);
        this.sinks.emitNext(updateEvent,
                Sinks.EmitFailureHandler.busyLooping(Duration.ofSeconds(2)));
    }
}
