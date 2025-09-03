package com.wondeveloper.common.config;

import com.wondeveloper.common.dto.SheetEvent;
import com.wondeveloper.common.publisher.SheetEventListenerImpl;
import com.wondeveloper.common.service.SheetEventListener;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Sinks;

@Configuration
public class SheetEventListenerConfig {

    @Bean
    public SheetEventListener sheetEventListener(){
        var sink = Sinks.many().multicast().<SheetEvent>onBackpressureBuffer();
        var flux = sink.asFlux();
        return new SheetEventListenerImpl(sink,flux);
    }
}
