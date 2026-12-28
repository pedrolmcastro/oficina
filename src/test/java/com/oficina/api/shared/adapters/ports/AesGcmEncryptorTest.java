package com.oficina.api.shared.adapters.ports;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public final class AesGcmEncryptorTest {
    private static final AesGcmEncryptor ENCRYPTOR = new AesGcmEncryptor(new byte[32]);

    @Nested
    public final class Decrypt {
        @Test
        void deveRecuperarPlaintext() {
            final var plaintext = "plaintext";
            assertThat(ENCRYPTOR.decrypt(ENCRYPTOR.encrypt(plaintext))).isEqualTo(plaintext);
        }
    }

    @Nested
    public final class Encrypt {
        @Test
        void deveCriarCiphertextsDiferentes() {
            final var plaintext = "plaintext";
            assertThat(ENCRYPTOR.encrypt(plaintext)).isNotEqualTo(ENCRYPTOR.encrypt(plaintext));
        }
    }
}
