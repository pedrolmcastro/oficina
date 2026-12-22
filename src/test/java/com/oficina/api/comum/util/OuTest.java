package com.oficina.api.comum.util;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public final class OuTest {
    @Nested
    public final class Primeiro {
        @Nested
        public final class Igualdade {
            @Test
            void deveSerDiferenteComValoresDiferentes() {
                final var lhs = new Ou.Primeiro<>(1);
                final var rhs = new Ou.Primeiro<>(2);
                assertThat(lhs).isNotEqualTo(rhs).doesNotHaveSameHashCodeAs(rhs);
            }

            @Test
            void deveSerDiferenteDoSeuValor() {
                final Object valor = 1;
                assertThat(new Ou.Primeiro<>(valor)).isNotEqualTo(valor);
            }

            @Test
            void deveSerIgualComValoresIguais() {
                final var valor = 1;
                final var lhs = new Ou.Primeiro<>(valor);
                final var rhs = new Ou.Primeiro<>(valor);
                assertThat(lhs).isEqualTo(rhs).hasSameHashCodeAs(rhs).isNotSameAs(rhs);
            }
        }
    }

    @Nested
    public final class Segundo {
        @Nested
        public final class Igualdade {
            @Test
            void deveSerDiferenteComValoresDiferentes() {
                final var lhs = new Ou.Segundo<>(1);
                final var rhs = new Ou.Segundo<>(2);
                assertThat(lhs).isNotEqualTo(rhs).doesNotHaveSameHashCodeAs(rhs);
            }

            @Test
            void deveSerDiferenteDoSeuValor() {
                final Object valor = 1;
                assertThat(new Ou.Segundo<>(valor)).isNotEqualTo(valor);
            }

            @Test
            void deveSerIgualComValoresIguais() {
                final var valor = 1;
                final var lhs = new Ou.Segundo<>(valor);
                final var rhs = new Ou.Segundo<>(valor);
                assertThat(lhs).isEqualTo(rhs).hasSameHashCodeAs(rhs).isNotSameAs(rhs);
            }
        }
    }

    @Nested
    public final class Igualdade {
        @Test
        void deveSerDiferenteComVariantesDiferentes() {
            final var valor = 1;
            final Ou<Object, Object> primeiro = new Ou.Primeiro<>(valor);
            final Ou<Object, Object> segundo = new Ou.Segundo<>(valor);
            assertThat(primeiro).isNotEqualTo(segundo);
        }
    }
}
