package com.oficina.api.comum.adaptadores.saida;

import com.oficina.api.comum.aplicacao.portas.saida.Telemetria;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import io.micrometer.observation.tck.TestObservationRegistry;
import io.micrometer.observation.tck.TestObservationRegistryAssert;
import io.vavr.control.Either;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public final class TelemetriaMicrometerTest {
    @Nested
    public final class Observar {
        private static final String IDENTIFICADOR = "identificador";
        private static final Telemetria.Tipo TIPO = Telemetria.Tipo.CASO_DE_USO;

        private TestObservationRegistry observationRegistry;
        private TelemetriaMicrometer telemetria;

        @BeforeEach
        void beforeEach() {
            observationRegistry = TestObservationRegistry.create();
            telemetria = new TelemetriaMicrometer(observationRegistry);
        }

        @Test
        void devePropagarErro() {
            final var erro = Either.left("erro");

            assertThat(telemetria.observar(TIPO, IDENTIFICADOR, () -> erro)).isSameAs(erro);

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

            assertThatThrownBy(() -> telemetria.observar(TIPO, IDENTIFICADOR, () -> {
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

            assertThat(telemetria.observar(TIPO, IDENTIFICADOR, () -> output)).isSameAs(output);

            TestObservationRegistryAssert.assertThat(observationRegistry).hasSingleObservationThat().doesNotHaveError();
        }

        @Test
        @SuppressFBWarnings(value = "DLS_DEAD_LOCAL_STORE")
        void deveRegistrarIdentificador() {
            final var _ = telemetria.observar(TIPO, IDENTIFICADOR, () -> Either.right(null));

            TestObservationRegistryAssert
                .assertThat(observationRegistry)
                .hasSingleObservationThat()
                .hasLowCardinalityKeyValue("operacao", IDENTIFICADOR);
        }

        @Test
        @SuppressFBWarnings(value = "DLS_DEAD_LOCAL_STORE")
        void deveRegistrarTipo() {
            final var _ = telemetria.observar(Telemetria.Tipo.CASO_DE_USO, IDENTIFICADOR, () -> Either.right(null));

            TestObservationRegistryAssert
                .assertThat(observationRegistry)
                .hasSingleObservationThat()
                .hasNameEqualTo("casodeuso");
        }
    }
}
