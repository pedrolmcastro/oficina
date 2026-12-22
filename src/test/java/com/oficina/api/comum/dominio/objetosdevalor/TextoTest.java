package com.oficina.api.comum.dominio.objetosdevalor;

import com.oficina.api.Factories;
import com.oficina.api.comum.util.Resultado;
import java.util.List;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import static com.oficina.api.Factories.texto;
import static com.oficina.api.ResultadoInstanceOfAssertFactory.erro;
import static com.oficina.api.ResultadoInstanceOfAssertFactory.ok;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.InstanceOfAssertFactories.type;

public final class TextoTest {
    @Nested
    public final class De {
        @ParameterizedTest
        @ValueSource(strings = { "", "Texto", "é", "€", "😀", "x́", "가", " \n" })
        void deveAceitarValorValido(final String valor) {
            assertThat(Texto.de(valor))
                .asInstanceOf(ok(Texto.class))
                .extracting(resultado -> resultado.valor().valor())
                .isEqualTo(valor);
        }

        @ParameterizedTest
        @ValueSource(ints = { 0x0378, 0xFDD0, 0x40000, 0x10FFFF })
        void deveRejeitarCodePointNaoAtribuido(final int codePoint) {
            assertThat(Texto.de(Character.toString(codePoint)))
                .asInstanceOf(erro(Texto.Erro.CodePointNaoAtribuido.class))
                .extracting(erro -> erro.valor().valor())
                .isEqualTo(codePoint);
        }

        @ParameterizedTest
        @ValueSource(ints = { 0xD800, 0xDBFF, 0xDC00, 0xDFFF })
        void deveRejeitarLoneSurrogate(final int codeUnit) {
            assertThat(Texto.de(Character.toString(codeUnit)))
                .asInstanceOf(type(Resultado.Erro.class))
                .extracting(erro -> erro.valor())
                .isInstanceOf(Texto.Erro.Encoding.class);
        }

        @ParameterizedTest
        @ValueSource(strings = { "é", "x̧́", "가", "Å" })
        void deveRejeitarValorNaoNormalizado(final String valor) {
            assertThat(Texto.de(valor))
                .asInstanceOf(type(Resultado.Erro.class))
                .extracting(erro -> erro.valor())
                .isInstanceOf(Texto.Erro.Normalizacao.class);
        }
    }

    @Nested
    public final class Igualdade {
        @Test
        void deveSerDiferenteComValoresDiferentes() {
            final var lhs = texto("Texto");
            final var rhs = texto("Outro");
            assertThat(lhs).isNotEqualTo(rhs).doesNotHaveSameHashCodeAs(rhs);
        }

        @Test
        void deveSerDiferenteDoSeuValor() {
            final var valor = "Texto";
            assertThat(texto(valor)).isNotEqualTo((Object) valor);
        }

        @Test
        void deveSerIgualComValoresIguais() {
            final var valor = "Texto";
            final var lhs = texto(valor);
            final var rhs = texto(valor);
            assertThat(lhs).isEqualTo(rhs).hasSameHashCodeAs(rhs).isNotSameAs(rhs);
        }

        @Test
        void deveSerIgualSeuClone() {
            final var texto = texto("Texto");
            final var clone = new Texto(texto);
            assertThat(texto).isEqualTo(clone).hasSameHashCodeAs(clone).isNotSameAs(clone);
        }
    }

    @Nested
    public final class Normalizar {
        @ParameterizedTest
        @CsvSource(value = { "é, é", "x̧́, x̧́", "가, 가", "Å, Å" })
        void deveAceitarValorNaoNormalizado(final String valor, final String esperado) {
            assertThat(Texto.normalizar(valor))
                .asInstanceOf(ok(Texto.class))
                .extracting(resultado -> resultado.valor().valor())
                .isEqualTo(esperado);
        }

        @ParameterizedTest
        @ValueSource(strings = { "", "Texto", "é", "😀", "x́", "가" })
        void deveAceitarValorNormalizado(final String valor) {
            assertThat(Texto.normalizar(valor))
                .asInstanceOf(ok(Texto.class))
                .extracting(resultado -> resultado.valor().valor())
                .isEqualTo(valor);
        }

        @ParameterizedTest
        @ValueSource(ints = { 0x0378, 0xFDD0, 0x40000, 0x10FFFF })
        void deveRejeitarCodePointNaoAtribuido(final int codePoint) {
            assertThat(Texto.normalizar(Character.toString(codePoint)))
                .asInstanceOf(erro(Texto.Erro.CodePointNaoAtribuido.class))
                .extracting(erro -> erro.valor().valor())
                .isEqualTo(codePoint);
        }

        @ParameterizedTest
        @ValueSource(ints = { 0xD800, 0xDBFF, 0xDC00, 0xDFFF })
        void deveRejeitarLoneSurrogate(final int codeUnit) {
            assertThat(Texto.normalizar(Character.toString(codeUnit)))
                .asInstanceOf(type(Resultado.Erro.class))
                .extracting(erro -> erro.valor())
                .isInstanceOf(Texto.Erro.Encoding.class);
        }
    }

    @Nested
    public final class Ordenacao {
        @Test
        void deveOrdenarPorValor() {
            assertThat(
                List
                    .of("", "A", "a", "a", "aa", "b", "é", "😀", Character.toString(0xE000))
                    .stream()
                    .map(Factories::texto)
            ).isSorted();
        }
    }

    @Nested
    public final class TamanhoCodePoints {
        @ParameterizedTest
        @ValueSource(strings = { "a", "é", "€" })
        void deveContarBMP(final String valor) {
            assertThat(texto(valor).tamanhoCodePoints()).isOne();
        }

        @ParameterizedTest
        @ValueSource(strings = { "😀", "𐐀" })
        void deveContarSurrogatePair(final String valor) {
            assertThat(texto(valor).tamanhoCodePoints()).isOne();
        }

        @Test
        void deveContarVazio() {
            assertThat(texto("").tamanhoCodePoints()).isZero();
        }
    }

    @Nested
    public final class TamanhoCodeUnits {
        @ParameterizedTest
        @ValueSource(strings = { "a", "é", "€" })
        void deveContarBMP(final String valor) {
            assertThat(texto(valor).tamanhoCodeUnits()).isOne();
        }

        @ParameterizedTest
        @ValueSource(strings = { "😀", "𐐀" })
        void deveContarSurrogatePair(final String valor) {
            assertThat(texto(valor).tamanhoCodeUnits()).isEqualTo(2);
        }

        @Test
        void deveContarVazio() {
            assertThat(texto("").tamanhoCodeUnits()).isZero();
        }
    }

    @Nested
    public final class ToString {
        @ParameterizedTest
        @ValueSource(strings = { "", "Texto" })
        void deveExporValor(final String valor) {
            assertThat(texto(valor)).hasToString(valor);
        }
    }
}
