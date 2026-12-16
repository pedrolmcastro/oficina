package com.oficina.api.comum.dominio.objetosdevalor;

import com.oficina.api.comum.util.Resultado;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static com.oficina.api.ResultadoInstanceOfAssertFactory.erro;
import static com.oficina.api.ResultadoInstanceOfAssertFactory.ok;
import static com.oficina.api.Util.extrair;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.InstanceOfAssertFactories.type;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public final class IdTest {
    @Nested
    public final class Fabrica {
        @Test
        void deveCriarIdsDiferentes() {
            final var fabrica = new Id.Fabrica(Clock.fixed(Instant.ofEpochMilli(0), ZoneOffset.UTC));
            assertThat(fabrica.criar()).isNotEqualTo(fabrica.criar());
        }

        @Test
        void deveCriarIdsOrdenadosPorMillisegundos() {
            final var relogio = mock(Clock.class);
            final var fabrica = new Id.Fabrica(relogio);

            when(relogio.millis()).thenReturn(0L);
            final var primeiro = fabrica.criar();

            when(relogio.millis()).thenReturn(1L);
            final var segundo = fabrica.criar();

            assertThat(segundo).isGreaterThan(primeiro);
        }
    }

    @Nested
    public final class Getters {
        @Test
        void deveExporValor() {
            final var valor = UUID.ofEpochMillis(0L);
            assertThat(extrair(Id.de(valor)).valor()).isEqualTo(valor);
        }
    }

    @Nested
    public final class Igualdade {
        @Test
        void deveSerDiferenteComValoresDiferentes() {
            final var lhs = extrair(Id.de("00000000-0000-7000-8000-000000000000"));
            final var rhs = extrair(Id.de("FFFFFFFF-FFFF-7FFF-BFFF-FFFFFFFFFFFF"));
            assertThat(lhs).isNotEqualTo(rhs).doesNotHaveSameHashCodeAs(rhs);
        }

        @Test
        void deveSerDiferenteDeOutrasClasses() {
            assertThat(extrair(Id.de("00000000-0000-7000-8000-000000000000"))).isNotEqualTo((Object) new Object() {});
        }

        @Test
        void deveSerIgualComValoresIguais() {
            final var valor = "00000000-0000-7000-8000-000000000000";
            final var lhs = extrair(Id.de(valor));
            final var rhs = extrair(Id.de(valor));
            assertThat(lhs).isEqualTo(rhs).hasSameHashCodeAs(rhs).isNotSameAs(rhs);
        }

        @Test
        void deveSerIgualSeuClone() {
            final var id = extrair(Id.de("00000000-0000-7000-8000-000000000000"));
            final var clone = new Id(id);
            assertThat(id).isEqualTo(clone).hasSameHashCodeAs(clone).isNotSameAs(clone);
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
                    .map(valor -> extrair(Id.de(valor)))
            ).isSorted();
        }
    }

    @Nested
    public final class Validacao {
        @ParameterizedTest
        @ValueSource(strings = {
            "",
            "invalido",
            "0-0-7000-8000-0",
            "#0000000-0000-7000-8000-000000000000",
            " 00000000-0000-7000-8000-000000000000" })
        void deveRejeitarFormatoInvalido(final String valor) {
            assertThat(Id.de(valor))
                .asInstanceOf(type(Resultado.Erro.class))
                .extracting(erro -> erro.valor())
                .isInstanceOf(Id.Erro.FormatoInvalido.class);
        }

        @ParameterizedTest
        @ValueSource(ints = { 0, 6, 7 })
        void deveRejeitarVarianteInvalida(final int variante) {
            assertThat(Id.de(new UUID(0x7000L, (long) variante << 61)))
                .asInstanceOf(erro(Id.Erro.VarianteInvalida.class))
                .extracting(erro -> erro.valor().variante())
                .isEqualTo(variante);
        }

        @ParameterizedTest
        @ValueSource(ints = { 0, 1, 2, 3, 4, 5, 6, 8, 9, 10, 11, 12, 13, 14, 15 })
        void deveRejeitarVersaoInvalida(final int versao) {
            assertThat(Id.de(new UUID((long) versao << 12, 0x8000000000000000L)))
                .asInstanceOf(erro(Id.Erro.VersaoInvalida.class))
                .extracting(erro -> erro.valor().versao())
                .isEqualTo(versao);
        }
    }

    @Nested
    public final class ToString {
        @Test
        void deveExporValor() {
            final var valor = "00000000-0000-7000-8000-000000000000";
            assertThat(Id.de(valor)).asInstanceOf(ok(Id.class)).extracting(id -> id.valor()).hasToString(valor);
        }
    }
}
