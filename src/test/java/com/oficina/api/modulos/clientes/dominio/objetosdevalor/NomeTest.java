package com.oficina.api.modulos.clientes.dominio.objetosdevalor;

import com.oficina.api.Factories;
import com.oficina.api.comum.dominio.objetosdevalor.Texto;
import com.oficina.api.comum.util.Ou;
import com.oficina.api.comum.util.Resultado;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import static com.oficina.api.Factories.nome;
import static com.oficina.api.Factories.texto;
import static com.oficina.api.InstanceOfAssertFactories.erro;
import static com.oficina.api.InstanceOfAssertFactories.ok;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.InstanceOfAssertFactories.type;

public final class NomeTest {
    @Nested
    public final class De {
        @ParameterizedTest
        @MethodSource(value = "validos")
        void deveAceitarValorValido(final String valor) {
            final var assertion = assertThat(Nome.de(valor))
                .asInstanceOf(ok(Nome.class))
                .extracting(resultado -> resultado.valor());
            assertion.extracting(nome -> nome.valor()).isEqualTo(valor);
            assertion.extracting(nome -> nome.texto().valor()).isEqualTo(valor);
        }

        @ParameterizedTest
        @ValueSource(ints = { 0, 10, 0x200B, 0x2028, 0x2029, 0xE000 })
        void deveRejeitarCodePointProibido(final int codePoint) {
            assertThat(Nome.de(texto(Character.toString(codePoint))))
                .asInstanceOf(erro(Nome.Erro.CodePointProibido.class))
                .extracting(resultado -> resultado.valor().codePoint())
                .isEqualTo(codePoint);
        }

        @ParameterizedTest
        @ValueSource(ints = { Nome.Erro.MuitoLongo.MAXIMO + 1, Nome.Erro.MuitoLongo.MAXIMO * 2 })
        void deveRejeitarMuitoLongo(final int tamanho) {
            assertThat(Nome.de(texto("A".repeat(tamanho))))
                .asInstanceOf(erro(Nome.Erro.MuitoLongo.class))
                .extracting(resultado -> resultado.valor().tamanho())
                .isEqualTo(tamanho);
        }

        @ParameterizedTest
        @ValueSource(strings = { "", "   ", "-😀", "‍" })
        void deveRejeitarSemConteudo(final String valor) {
            assertThat(Nome.de(texto(valor)))
                .asInstanceOf(type(Resultado.Erro.class))
                .extracting(resultado -> resultado.valor())
                .isInstanceOf(Nome.Erro.SemConteudo.class);
        }

        @Test
        void deveRejeitarTextoInvalido() {
            assertThat(Nome.de("é"))
                .asInstanceOf(erro(Ou.Primeiro.class))
                .extracting(resultado -> resultado.valor().valor())
                .isInstanceOf(Texto.Erro.class);
        }

        private static Stream<String> validos() {
            return Stream.of("A", "1", "A ", "A-", "A😀", "A‍", "x́", "𐐀".repeat(Nome.Erro.MuitoLongo.MAXIMO));
        }
    }

    @Nested
    public final class Igualdade {
        @Test
        void deveSerDiferenteComValoresDiferentes() {
            final var lhs = nome("Nome");
            final var rhs = nome("Outro");
            assertThat(lhs).isNotEqualTo(rhs).doesNotHaveSameHashCodeAs(rhs);
        }

        @Test
        void deveSerDiferenteDoSeuValor() {
            final var valor = "Nome";
            assertThat(nome(valor)).isNotEqualTo((Object) valor).isNotEqualTo((Object) texto(valor));
        }

        @Test
        void deveSerIgualComValoresIguais() {
            final var valor = "Nome";
            final var lhs = nome(valor);
            final var rhs = nome(valor);
            assertThat(lhs).isEqualTo(rhs).hasSameHashCodeAs(rhs).isNotSameAs(rhs);
        }

        @Test
        void deveSerIgualSeuClone() {
            final var nome = nome("Nome");
            final var clone = new Nome(nome);
            assertThat(nome).isEqualTo(clone).hasSameHashCodeAs(clone).isNotSameAs(clone);
        }
    }

    @Nested
    public final class Ordenacao {
        @Test
        void deveOrdenarPorValor() {
            assertThat(List.of("A", "a", "aa", "b", "é", "𐐀").stream().map(Factories::nome)).isSorted();
        }
    }

    @Nested
    public final class ToString {
        @Test
        void deveOcultarValor() {
            final var valor = "Nome";
            assertThat(nome(valor).toString()).doesNotContain(valor);
        }
    }
}
