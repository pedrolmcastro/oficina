package com.oficina.api.modules.clientes.infrastructure.spring;

import com.oficina.api.shared.adapters.ports.HmacSha256BlindIndexer;
import com.oficina.api.shared.application.ports.BlindIndexer;
import java.util.Base64;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ClientesBlindIndexerConfiguration {
    @Bean
    BlindIndexer documentoBlindIndexer(@Value(value = "${app.clientes.chave-hash}") final String key) {
        return new HmacSha256BlindIndexer(Base64.getDecoder().decode(key));
    }
}
