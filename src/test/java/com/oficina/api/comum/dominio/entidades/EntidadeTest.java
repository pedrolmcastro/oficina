package com.oficina.api.comum.dominio.entidades;

import com.oficina.api.comum.dominio.objetosdevalor.Id;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public final class EntidadeTest {
    @Nested
    public final class Constructor {
        @Test
        void deveAceitarId() {
            final var id = Id.Factory.DEFAULT.criar();
            assertThat(new Entidade(id) {}.id()).isEqualTo(id);
        }

        @Test
        void deveCriarIdsDiferentes() {
            assertThat(new Entidade() {}.id()).isNotEqualTo(new Entidade() {}.id());
        }
    }

    @Nested
    public final class Igualdade {
        @Test
        void deveSerDiferenteComIdsDiferentes() {
            final Entidade lhs = new Entidade() {};
            final Entidade rhs = new Entidade() {};
            assertThat(lhs).isNotEqualTo(rhs).doesNotHaveSameHashCodeAs(rhs);
        }

        @Test
        void deveSerDiferenteDeOutrasClasses() {
            assertThat(new Entidade() {}).isNotEqualTo((Object) new Object() {});
        }

        @Test
        void deveSerIgualComIdsIguais() {
            final var id = Id.Factory.DEFAULT.criar();
            final Entidade lhs = new Entidade(id) {};
            final Entidade rhs = new Entidade(id) {};
            assertThat(lhs).isEqualTo(rhs).hasSameHashCodeAs(rhs);
        }
    }
}
