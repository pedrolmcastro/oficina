package com.oficina.api.shared.domain.entities;

import com.oficina.api.shared.domain.valueobjects.Id;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public final class EntityTest {
    @Nested
    public final class Constructor {
        @Test
        void deveAceitarId() {
            final var id = Id.Factory.DEFAULT.criar();
            assertThat(new Entity(id) {}.id()).isEqualTo(id);
        }

        @Test
        void deveCriarIdsDiferentes() {
            assertThat(new Entity() {}.id()).isNotEqualTo(new Entity() {}.id());
        }
    }

    @Nested
    public final class Igualdade {
        @Test
        void deveSerDiferenteComIdsDiferentes() {
            final Entity lhs = new Entity() {};
            final Entity rhs = new Entity() {};
            assertThat(lhs).isNotEqualTo(rhs).doesNotHaveSameHashCodeAs(rhs);
        }

        @Test
        void deveSerDiferenteDeOutrasClasses() {
            assertThat(new Entity() {}).isNotEqualTo((Object) new Object() {});
        }

        @Test
        void deveSerIgualComIdsIguais() {
            final var id = Id.Factory.DEFAULT.criar();
            final Entity lhs = new Entity(id) {};
            final Entity rhs = new Entity(id) {};
            assertThat(lhs).isEqualTo(rhs).hasSameHashCodeAs(rhs);
        }
    }
}
