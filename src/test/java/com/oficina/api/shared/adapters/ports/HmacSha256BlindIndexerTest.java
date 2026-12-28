package com.oficina.api.shared.adapters.ports;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public final class HmacSha256BlindIndexerTest {
    @Nested
    public final class Apply {
        private static final HmacSha256BlindIndexer INDEXER = new HmacSha256BlindIndexer(new byte[] { 1, });

        @Test
        void deveSerDiferenteComValoresDiferentes() {
            assertThat(INDEXER.apply("input")).isNotEqualTo(INDEXER.apply("outro"));
        }

        @Test
        void deveSerIgualComValoresIguais() {
            final var input = "input";
            assertThat(INDEXER.apply(input)).isEqualTo(INDEXER.apply(input));
        }
    }
}
