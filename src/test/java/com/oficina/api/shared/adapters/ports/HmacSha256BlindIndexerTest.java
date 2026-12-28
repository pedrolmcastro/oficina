package com.oficina.api.shared.adapters.ports;

import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mockStatic;

public final class HmacSha256BlindIndexerTest {
    @Nested
    public final class Apply {
        private static final HmacSha256BlindIndexer INDEXER = new HmacSha256BlindIndexer(new byte[] { 1, });

        @Test
        void devePropagarGeneralSecurityException() {
            final var exception = new NoSuchAlgorithmException();

            try (final var mac = mockStatic(Mac.class)) {
                mac.when(() -> Mac.getInstance(anyString())).thenThrow(exception);

                assertThatThrownBy(() -> INDEXER.apply("valor"))
                    .isExactlyInstanceOf(IllegalStateException.class)
                    .hasCause(exception);
            }
        }

        @Test
        void deveSerDiferenteComValoresDiferentes() {
            assertThat(INDEXER.apply("valor")).isNotEqualTo(INDEXER.apply("outro"));
        }

        @Test
        void deveSerIgualComValoresIguais() {
            final var valor = "valor";
            assertThat(INDEXER.apply(valor)).isEqualTo(INDEXER.apply(valor));
        }
    }
}
