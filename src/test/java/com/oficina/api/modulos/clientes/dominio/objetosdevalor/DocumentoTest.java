package com.oficina.api.modulos.clientes.dominio.objetosdevalor;

import com.oficina.api.Factories;
import java.util.List;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import static com.oficina.api.Factories.documento;
import static com.oficina.api.InstanceOfAssertFactories.erro;
import static com.oficina.api.InstanceOfAssertFactories.ok;
import static org.assertj.core.api.Assertions.assertThat;

public final class DocumentoTest {
    @Nested
    public final class De {
        @ParameterizedTest
        @ValueSource(strings = { "12345678909", "12345678901230" })
        void deveAceitarValorValido(final String valor) {
            assertThat(Documento.de(valor))
                .asInstanceOf(ok(Documento.class))
                .extracting(resultado -> resultado.get())
                .isEqualTo(documento(valor));
        }

        @ParameterizedTest
        @ValueSource(ints = { 'A', ' ', '-', 0xFF11, 0x1F600 })
        void deveRejeitarCodePointInvalido(final int codePoint) {
            assertThat(
                Documento
                    .de(
                        Character
                            .toString(codePoint)
                            .repeat(Documento.Erro.Tamanho.CNPJ / Character.charCount(codePoint))
                    )
            )
                .asInstanceOf(erro(Documento.Erro.CodePoint.class))
                .extracting(resultado -> resultado.getLeft().codePoint())
                .isEqualTo(codePoint);
        }

        @ParameterizedTest
        @ValueSource(strings = { "00000000000", "11111111111", "99999999999999" })
        void deveRejeitarDigitosIguais(final String valor) {
            assertThat(Documento.de(valor))
                .asInstanceOf(erro(Documento.Erro.DigitosIguais.class))
                .extracting(resultado -> resultado.getLeft())
                .isEqualTo(new Documento.Erro.DigitosIguais());
        }

        @ParameterizedTest
        @CsvSource(value = { "12345678919, 0, 1", "12345678901200, 3, 0" })
        void deveRejeitarPrimeiroDigitoVerificadorInvalido(final String valor, final int esperado, final int recebido) {
            assertThat(Documento.de(valor))
                .asInstanceOf(erro(Documento.Erro.DigitoVerificador.Primeiro.class))
                .extracting(resultado -> resultado.getLeft())
                .satisfies(erro -> {
                    assertThat(erro.esperado()).isEqualTo(esperado);
                    assertThat(erro.recebido()).isEqualTo(recebido);
                });
        }

        @ParameterizedTest
        @CsvSource(value = { "12345678900, 9, 0", "12345678901231, 0, 1" })
        void deveRejeitarSegundoDigitoVerificadorInvalido(final String valor, final int esperado, final int recebido) {
            assertThat(Documento.de(valor))
                .asInstanceOf(erro(Documento.Erro.DigitoVerificador.Segundo.class))
                .extracting(resultado -> resultado.getLeft())
                .satisfies(erro -> {
                    assertThat(erro.esperado()).isEqualTo(esperado);
                    assertThat(erro.recebido()).isEqualTo(recebido);
                });
        }

        @ParameterizedTest
        @ValueSource(strings = { "", "1", "1234567890", "123456789012", "1234567890123", "123456789012345" })
        void deveRejeitarTamanhoInvalido(final String valor) {
            assertThat(Documento.de(valor))
                .asInstanceOf(erro(Documento.Erro.Tamanho.class))
                .extracting(resultado -> resultado.getLeft().tamanho())
                .isEqualTo(valor.length());
        }
    }

    @Nested
    public final class Igualdade {
        @Test
        void deveSerDiferenteComValoresDiferentes() {
            final var lhs = documento("52998224725");
            final var rhs = documento("12345678901230");
            assertThat(lhs).isNotEqualTo(rhs).doesNotHaveSameHashCodeAs(rhs);
        }

        @Test
        void deveSerDiferenteDoSeuValor() {
            final var valor = "12345678909";
            assertThat(documento(valor)).isNotEqualTo((Object) valor);
        }

        @Test
        void deveSerIgualComValoresIguais() {
            final var valor = "12345678909";
            final var lhs = documento(valor);
            final var rhs = documento(valor);
            assertThat(lhs).isEqualTo(rhs).hasSameHashCodeAs(rhs).isNotSameAs(rhs);
        }
    }

    @Nested
    public final class Ordenacao {
        @Test
        void deveOrdenarPorValor() {
            assertThat(
                List
                    .of("01234567890", "12345678901230", "12345678909", "23456789092")
                    .stream()
                    .map(Factories::documento)
            ).isSorted();
        }
    }

    @Nested
    public final class ToString {
        @Test
        void deveOcultarValor() {
            final var valor = "12345678909";
            assertThat(documento(valor).toString()).doesNotContain(valor);
        }
    }
}
