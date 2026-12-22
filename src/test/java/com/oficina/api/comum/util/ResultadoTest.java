package com.oficina.api.comum.util;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public final class ResultadoTest {
    @Nested
    public final class Erro {
        @Nested
        public final class Igualdade {
            @Test
            void deveSerDiferenteComValoresDiferentes() {
                final var lhs = new Resultado.Erro<>(1);
                final var rhs = new Resultado.Erro<>(2);
                assertThat(lhs).isNotEqualTo(rhs).doesNotHaveSameHashCodeAs(rhs);
            }

            @Test
            void deveSerDiferenteDoSeuValor() {
                final Object valor = 1;
                final var resultado = new Resultado.Erro<>(valor);
                assertThat(resultado).isNotEqualTo(valor);
            }

            @Test
            void deveSerIgualComValoresIguais() {
                final var valor = 1;
                final var lhs = new Resultado.Erro<>(valor);
                final var rhs = new Resultado.Erro<>(valor);
                assertThat(lhs).isEqualTo(rhs).hasSameHashCodeAs(rhs).isNotSameAs(rhs);
            }
        }
    }

    @Nested
    public final class Ok {
        @Nested
        public final class Igualdade {
            @Test
            void deveSerDiferenteComValoresDiferentes() {
                final var lhs = new Resultado.Ok<>(1);
                final var rhs = new Resultado.Ok<>(2);
                assertThat(lhs).isNotEqualTo(rhs).doesNotHaveSameHashCodeAs(rhs);
            }

            @Test
            void deveSerDiferenteDoSeuValor() {
                final Object valor = 1;
                final var resultado = new Resultado.Ok<>(valor);
                assertThat(resultado).isNotEqualTo(valor);
            }

            @Test
            void deveSerIgualComValoresIguais() {
                final var valor = 1;
                final var lhs = new Resultado.Ok<>(valor);
                final var rhs = new Resultado.Ok<>(valor);
                assertThat(lhs).isEqualTo(rhs).hasSameHashCodeAs(rhs).isNotSameAs(rhs);
            }
        }
    }

    @Nested
    public final class Igualdade {
        @Test
        void deveSerDiferenteComVariantesDiferentes() {
            final var valor = 1;
            final Resultado<Object, Object> erro = new Resultado.Erro<>(valor);
            final Resultado<Object, Object> ok = new Resultado.Ok<>(valor);
            assertThat(erro).isNotEqualTo(ok);
        }
    }
}
