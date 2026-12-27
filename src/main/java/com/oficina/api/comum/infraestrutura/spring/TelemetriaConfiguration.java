package com.oficina.api.comum.infraestrutura.spring;

import com.oficina.api.comum.adaptadores.saida.TelemetriaMicrometer;
import com.oficina.api.comum.aplicacao.portas.saida.Telemetria;
import io.micrometer.observation.ObservationRegistry;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TelemetriaConfiguration {
    @Bean
    Telemetria telemetria(final ObservationRegistry observationRegistry) {
        return new TelemetriaMicrometer(observationRegistry);
    }
}
