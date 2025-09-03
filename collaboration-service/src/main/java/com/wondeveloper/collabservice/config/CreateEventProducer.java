package com.wondeveloper.collabservice.config;

import com.wondeveloper.collabservice.mapper.EventMapper;
import com.wondeveloper.common.dto.SheetCreatedDto;
import com.wondeveloper.common.dto.SheetEvent;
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
public class CreateEventProducer {

    private final Sinks.Many<SheetEvent.SheetCreatedEvent> sinks = Sinks.many().multicast().onBackpressureBuffer();
    private final Flux<SheetEvent.SheetCreatedEvent> flux = sinks.asFlux();

    @Bean
    public Supplier<Flux<Message<SheetEvent>>> createProducer(){
        return () -> this.flux
                .doOnNext(p -> log.info("Event emitting : {}", p))
                .map(EventMapper::convertToMessage) // automatically infers correct subtype
                .doOnNext(p -> log.info("Event emitted: {}", p));
    }


    public void emitEvents(SheetCreatedDto sheetCreatedDto){
        SheetEvent.SheetCreatedEvent updateEvent = SheetEventMapper.toSheetCreatedEvent(sheetCreatedDto);
        this.sinks.emitNext(updateEvent,
                Sinks.EmitFailureHandler.busyLooping(Duration.ofSeconds(2)));
    }
}
