package com.oficina.api.shared.infrastructure.spring;

import com.oficina.api.shared.adapters.ports.MicrometerObservability;
import com.oficina.api.shared.application.ports.Observability;
import io.micrometer.observation.ObservationRegistry;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ObservablityConfiguration {
    @Bean
    Observability observability(final ObservationRegistry observationRegistry) {
        return new MicrometerObservability(observationRegistry);
    }
}
