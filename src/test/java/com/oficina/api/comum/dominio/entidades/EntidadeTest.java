package com.oficina.api.comum.dominio.entidades;

import com.oficina.api.Fixtures.Ids;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public final class EntidadeTest {
    @Nested
    public final class Criacao {
        @Test
        void deveArmazenarId() {
            final var id = Ids.MENOR;
            assertThat(new Entidade(id) {}.id()).isEqualTo(id);
        }
    }

    @Nested
    public final class Igualdade {
        @Test
        void deveSerDiferenteComIdsDiferentes() {
            final Entidade lhs = new Entidade(Ids.MENOR) {};
            final Entidade rhs = new Entidade(Ids.MAIOR) {};
            assertThat(lhs).isNotEqualTo(rhs).doesNotHaveSameHashCodeAs(rhs);
        }

        @Test
        void deveSerDiferenteDeOutrasClasses() {
            assertThat(new Entidade() {}).isNotEqualTo((Object) new Object() {});
        }

        @Test
        void deveSerIgualComIdsIguais() {
            final var id = Ids.MENOR;
            final Entidade lhs = new Entidade(id) {};
            final Entidade rhs = new Entidade(id) {};
            assertThat(lhs).isEqualTo(rhs).hasSameHashCodeAs(rhs);
        }
    }
}
