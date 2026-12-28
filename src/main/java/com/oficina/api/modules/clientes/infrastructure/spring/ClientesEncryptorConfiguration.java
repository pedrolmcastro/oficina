package com.oficina.api.modules.clientes.infrastructure.spring;

import com.oficina.api.shared.adapters.ports.AesGcmEncryptor;
import com.oficina.api.shared.application.ports.Encryptor;
import java.util.Base64;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ClientesEncryptorConfiguration {
    @Bean
    Encryptor documentoEncryptor(@Value(value = "${app.clientes.chave-criptografia}") final String key) {
        return new AesGcmEncryptor(Base64.getDecoder().decode(key));
    }
}
