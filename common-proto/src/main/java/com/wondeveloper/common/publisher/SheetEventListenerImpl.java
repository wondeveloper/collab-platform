package com.wondeveloper.common.publisher;

import com.wondeveloper.common.dto.SheetCreatedDto;
import com.wondeveloper.common.dto.SheetEvent;
import com.wondeveloper.common.events.EventPublisher;
import com.wondeveloper.common.mapper.SheetEventMapper;
import com.wondeveloper.common.service.SheetEventListener;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;

import java.time.Duration;

@RequiredArgsConstructor
public class SheetEventListenerImpl implements SheetEventListener, EventPublisher<SheetEvent> {

    private final Sinks.Many<SheetEvent> sinks;
    private final Flux<SheetEvent> flux;

    @Override
    public Flux<SheetEvent> publish() {
        return this.flux;
    }

    @Override
    public void emitSheetCreated(SheetCreatedDto dto) {
        var event = SheetEventMapper.toSheetCreatedEvent(dto);
        this.sinks.emitNext(event,
                Sinks.EmitFailureHandler.busyLooping(Duration.ofSeconds(1))
        );
    }
}
