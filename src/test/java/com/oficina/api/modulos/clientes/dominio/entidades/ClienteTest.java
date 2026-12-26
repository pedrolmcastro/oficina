package com.oficina.api.modulos.clientes.dominio.entidades;

import com.oficina.api.comum.dominio.objetosdevalor.Id;
import com.oficina.api.modulos.clientes.dominio.objetosdevalor.Documento;
import com.oficina.api.modulos.clientes.dominio.objetosdevalor.EnderecoEmail;
import com.oficina.api.modulos.clientes.dominio.objetosdevalor.Nome;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import static com.oficina.api.Factories.documento;
import static com.oficina.api.Factories.enderecoEmail;
import static com.oficina.api.Factories.nome;
import static org.assertj.core.api.Assertions.assertThat;

public final class ClienteTest {
    private static final Documento DOCUMENTO = documento("12345678909");
    private static final EnderecoEmail ENDERECO_EMAIL = enderecoEmail("email@exemplo.com");
    private static final Nome NOME = nome("Nome");

    @Nested
    public final class Constructor {
        @Test
        void deveAceitarId() {
            final var id = Id.Factory.DEFAULT.criar();
            assertThat(new Cliente(id, DOCUMENTO, ENDERECO_EMAIL, NOME).id()).isEqualTo(id);
        }
    }

    @Nested
    public final class Criacao {
        @Test
        void deveCriarIdsDiferentes() {
            assertThat(Cliente.criar(DOCUMENTO, ENDERECO_EMAIL, NOME).id())
                .isNotEqualTo(Cliente.criar(DOCUMENTO, ENDERECO_EMAIL, NOME).id());
        }
    }

    @Nested
    public final class Estado {
        private Cliente cliente;

        @BeforeEach
        void beforeEach() {
            cliente = Cliente.criar(DOCUMENTO, ENDERECO_EMAIL, NOME);
        }

        @Test
        void deveAtualizarDocumento() {
            final var documento = documento("12345678901230");
            cliente.setDocumento(documento);
            assertThat(cliente.documento()).isEqualTo(documento);
        }

        @Test
        void deveAtualizarEnderecoEmail() {
            final var enderecoEmail = enderecoEmail("outro@exemplo.com");
            cliente.setEnderecoEmail(enderecoEmail);
            assertThat(cliente.enderecoEmail()).isEqualTo(enderecoEmail);
        }

        @Test
        void deveAtualizarNome() {
            final var nome = nome("Outro");
            cliente.setNome(nome);
            assertThat(cliente.nome()).isEqualTo(nome);
        }
    }
}
