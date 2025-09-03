package com.wondeveloper.common.events;

import com.wondeveloper.common.dto.DomainEvent;
import reactor.core.publisher.Flux;

public interface EventPublisher <T extends DomainEvent> {

    Flux<T> publish();
}
