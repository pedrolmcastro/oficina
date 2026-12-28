package com.oficina.api.shared.adapters.ports;

import com.oficina.api.shared.application.ports.Observability;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import io.micrometer.observation.tck.TestObservationRegistry;
import io.micrometer.observation.tck.TestObservationRegistryAssert;
import io.vavr.control.Either;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public final class MicrometerObservabilityTest {
    @Nested
    public final class Accept {
        private static final String IDENTIFICADOR = "identificador";
        private static final Observability.Tipo TIPO = Observability.Tipo.USE_CASE;

        private MicrometerObservability observability;
        private TestObservationRegistry observationRegistry;

        @BeforeEach
        void beforeEach() {
            observationRegistry = TestObservationRegistry.create();
            observability = new MicrometerObservability(observationRegistry);
        }

        @Test
        void devePropagarErro() {
            final var erro = Either.left("erro");

            assertThat(observability.accept(TIPO, IDENTIFICADOR, () -> erro)).isSameAs(erro);

            TestObservationRegistryAssert
                .assertThat(observationRegistry)
                .hasSingleObservationThat()
                .assertThatError()
                .hasMessage("erro");
        }

        @Test
        @SuppressFBWarnings(value = "RV_RETURN_VALUE_IGNORED")
        void devePropagarException() {
            final var exception = new IllegalStateException();

            assertThatThrownBy(() -> observability.accept(TIPO, IDENTIFICADOR, () -> {
                throw exception;
            })).isSameAs(exception);

            TestObservationRegistryAssert
                .assertThat(observationRegistry)
                .hasSingleObservationThat()
                .hasError(exception);
        }

        @Test
        void devePropagarOutput() {
            final Either<String, String> output = Either.right("output");

            assertThat(observability.accept(TIPO, IDENTIFICADOR, () -> output)).isSameAs(output);

            TestObservationRegistryAssert.assertThat(observationRegistry).hasSingleObservationThat().doesNotHaveError();
        }

        @Test
        @SuppressFBWarnings(value = "DLS_DEAD_LOCAL_STORE")
        void deveRegistrarIdentificador() {
            final var _ = observability.accept(TIPO, IDENTIFICADOR, () -> Either.right(null));

            TestObservationRegistryAssert
                .assertThat(observationRegistry)
                .hasSingleObservationThat()
                .hasLowCardinalityKeyValue("operacao", IDENTIFICADOR);
        }

        @Test
        @SuppressFBWarnings(value = "DLS_DEAD_LOCAL_STORE")
        void deveRegistrarTipo() {
            final var _ = observability.accept(Observability.Tipo.USE_CASE, IDENTIFICADOR, () -> Either.right(null));

            TestObservationRegistryAssert
                .assertThat(observationRegistry)
                .hasSingleObservationThat()
                .hasNameEqualTo("usecase");
        }
    }
}
