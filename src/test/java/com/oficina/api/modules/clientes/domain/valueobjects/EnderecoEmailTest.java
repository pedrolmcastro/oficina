package com.oficina.api.modules.clientes.domain.valueobjects;

import com.oficina.api.Factories;
import java.util.List;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static com.oficina.api.Factories.enderecoEmail;
import static com.oficina.api.InstanceOfAssertFactories.left;
import static com.oficina.api.InstanceOfAssertFactories.right;
import static org.assertj.core.api.Assertions.assertThat;

public final class EnderecoEmailTest {
    @Nested
    public final class De {
        @ParameterizedTest
        @ValueSource(strings = { "email@exemplo.com", "email.estendido+tag@exemplo.com.br" })
        void deveAceitarValorValido(final String valor) {
            assertThat(EnderecoEmail.de(valor))
                .asInstanceOf(right(EnderecoEmail.class))
                .extracting(resultado -> resultado.get().valor())
                .isEqualTo(valor);
        }

        @ParameterizedTest
        @ValueSource(strings = {
            " ",
            "email",
            "email@localhost",
            "email@@exemplo.com",
            "email@exemplo",
            " email@exemplo.com" })
        void deveRejeitarFormatoInvalido(final String valor) {
            assertThat(EnderecoEmail.de(valor))
                .asInstanceOf(left(EnderecoEmail.Erro.Formatacao.class))
                .extracting(resultado -> resultado.getLeft())
                .isEqualTo(new EnderecoEmail.Erro.Formatacao());
        }
    }

    @Nested
    public final class Igualdade {
        @Test
        void deveSerDiferenteComValoresDiferentes() {
            final var lhs = enderecoEmail("email@exemplo.com");
            final var rhs = enderecoEmail("outro@exemplo.com");
            assertThat(lhs).isNotEqualTo(rhs).doesNotHaveSameHashCodeAs(rhs);
        }

        @Test
        void deveSerDiferenteDoSeuValor() {
            final var valor = "email@exemplo.com";
            assertThat(enderecoEmail(valor)).isNotEqualTo((Object) valor);
        }

        @Test
        void deveSerIgualComValoresIguais() {
            final var valor = "email@exemplo.com";
            final var lhs = enderecoEmail(valor);
            final var rhs = enderecoEmail(valor);
            assertThat(lhs).isEqualTo(rhs).hasSameHashCodeAs(rhs).isNotSameAs(rhs);
        }
    }

    @Nested
    public final class Ordenacao {
        @Test
        void deveOrdenarPorValor() {
            assertThat(
                List
                    .of("A@exemplo.com", "a@exemplo.com", "aa@exemplo.com", "b@exemplo.com")
                    .stream()
                    .map(Factories::enderecoEmail)
            ).isSorted();
        }
    }

    @Nested
    public final class ToString {
        @Test
        void deveExporValor() {
            final var valor = "nome@exemplo.com";
            assertThat(enderecoEmail(valor)).hasToString(valor);
        }
    }
}
