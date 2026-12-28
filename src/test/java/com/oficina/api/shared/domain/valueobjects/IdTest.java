package com.oficina.api.shared.domain.valueobjects;

import com.oficina.api.Factories;
import io.vavr.control.Either;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static com.oficina.api.Factories.id;
import static com.oficina.api.InstanceOfAssertFactories.left;
import static com.oficina.api.InstanceOfAssertFactories.right;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.InstanceOfAssertFactories.type;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public final class IdTest {
    @Nested
    public final class De {
        @Test
        void deveAceitarValorValido() {
            final var valor = UUID.ofEpochMillis(0);
            assertThat(Id.de(valor))
                .asInstanceOf(right(Id.class))
                .extracting(resultado -> resultado.get().valor())
                .isEqualTo(valor);
        }

        @ParameterizedTest
        @ValueSource(strings = {
            "",
            "invalido",
            "0-0-7000-8000-0",
            "#0000000-0000-7000-8000-000000000000",
            " 00000000-0000-7000-8000-000000000000" })
        void deveRejeitarFormatacaoInvalida(final String valor) {
            assertThat(Id.de(valor))
                .asInstanceOf(type(Either.Left.class))
                .extracting(resultado -> resultado.getLeft())
                .isInstanceOf(Id.Erro.Formatacao.class);
        }

        @ParameterizedTest
        @ValueSource(ints = { 0, 6, 7 })
        void deveRejeitarVarianteInvalida(final int variante) {
            assertThat(Id.de(new UUID(0x7000L, (long) variante << 61)))
                .asInstanceOf(left(Id.Erro.Variante.class))
                .extracting(resultado -> resultado.getLeft().variante())
                .isEqualTo(variante);
        }

        @ParameterizedTest
        @ValueSource(ints = { 0, 1, 2, 3, 4, 5, 6, 8, 9, 10, 11, 12, 13, 14, 15 })
        void deveRejeitarVersaoInvalida(final int versao) {
            assertThat(Id.de(new UUID((long) versao << 12, 0x8000000000000000L)))
                .asInstanceOf(left(Id.Erro.Versao.class))
                .extracting(resultado -> resultado.getLeft().versao())
                .isEqualTo(versao);
        }
    }

    @Nested
    public final class Factory {
        @Test
        void deveCriarIdsDiferentes() {
            final var fabrica = new Id.Factory(Clock.fixed(Instant.ofEpochMilli(0), ZoneOffset.UTC));
            assertThat(fabrica.criar()).isNotEqualTo(fabrica.criar());
        }

        @Test
        void deveCriarIdsOrdenadosPorMillisegundos() {
            final var relogio = mock(Clock.class);
            final var fabrica = new Id.Factory(relogio);

            when(relogio.millis()).thenReturn(0L);
            final var primeiro = fabrica.criar();

            when(relogio.millis()).thenReturn(1L);
            final var segundo = fabrica.criar();

            assertThat(segundo).isGreaterThan(primeiro);
        }
    }

    @Nested
    public final class Igualdade {
        @Test
        void deveSerDiferenteComValoresDiferentes() {
            final var lhs = id("00000000-0000-7000-8000-000000000000");
            final var rhs = id("FFFFFFFF-FFFF-7FFF-BFFF-FFFFFFFFFFFF");
            assertThat(lhs).isNotEqualTo(rhs).doesNotHaveSameHashCodeAs(rhs);
        }

        @Test
        void deveSerDiferenteDeOutrasClasses() {
            assertThat(id("00000000-0000-7000-8000-000000000000")).isNotEqualTo((Object) new Object() {});
        }

        @Test
        void deveSerIgualComValoresIguais() {
            final var valor = "00000000-0000-7000-8000-000000000000";
            final var lhs = id(valor);
            final var rhs = id(valor);
            assertThat(lhs).isEqualTo(rhs).hasSameHashCodeAs(rhs).isNotSameAs(rhs);
        }
    }

    @Nested
    public final class Ordenacao {
        @Test
        void deveOrdenarPorValor() {
            assertThat(
                List
                    .of(
                        "00000000-0000-7000-8000-000000000000",
                        "00000000-0000-7000-BFFF-FFFFFFFFFFFF",
                        "FFFFFFFF-FFFF-7FFF-BFFF-FFFFFFFFFFFF"
                    )
                    .stream()
                    .map(Factories::id)
            ).isSorted();
        }
    }

    @Nested
    public final class ToString {
        @Test
        void deveExporValor() {
            final var valor = "00000000-0000-7000-8000-000000000000";
            assertThat(Id.de(valor))
                .asInstanceOf(right(Id.class))
                .extracting(resultado -> resultado.get())
                .hasToString(valor);
        }
    }
}
