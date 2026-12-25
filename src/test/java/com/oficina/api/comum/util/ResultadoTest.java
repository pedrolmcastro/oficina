package com.oficina.api.comum.util;

import java.util.function.Function;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import static com.oficina.api.InstanceOfAssertFactories.ok;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.InstanceOfAssertFactories.type;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

public final class ResultadoTest {
    @Nested
    public final class Encadear {
        @Test
        void deveRejeitarPrimeiroErro() {
            final Function<Object, Resultado<Object, Boolean>> transformacao = mock();
            assertThat(new Resultado.Erro<>(1).encadear(transformacao))
                .asInstanceOf(type(Resultado.Erro.class))
                .extracting(resultado -> resultado.valor())
                .isInstanceOf(Ou.Primeiro.class);
            verify(transformacao, never()).apply(any());
        }

        @Test
        void deveRejeitarSegundoErro() {
            assertThat(new Resultado.Ok<>(0).encadear(_ -> new Resultado.Erro<>(1)))
                .asInstanceOf(type(Resultado.Erro.class))
                .extracting(resultado -> resultado.valor())
                .isInstanceOf(Ou.Segundo.class);
        }

        @Test
        void deveTransformarOk() {
            assertThat(new Resultado.Ok<>(0).encadear(valor -> new Resultado.Ok<>(valor + 1)))
                .asInstanceOf(ok(Integer.class))
                .extracting(resultado -> resultado.valor())
                .isEqualTo(1);
        }
    }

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
                assertThat(new Resultado.Erro<>(valor)).isNotEqualTo(valor);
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
                assertThat(new Resultado.Ok<>(valor)).isNotEqualTo(valor);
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
