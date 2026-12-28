package com.oficina.api.shared.adapters.ports;

import com.google.errorprone.annotations.CheckReturnValue;
import com.oficina.api.shared.application.ports.Observability;
import io.micrometer.observation.Observation;
import io.micrometer.observation.ObservationRegistry;
import io.vavr.control.Either;
import java.util.Locale;
import java.util.function.Supplier;

@CheckReturnValue
public final class MicrometerObservability implements Observability {
    private final ObservationRegistry observationRegistry;

    public MicrometerObservability(final ObservationRegistry observationRegistry) {
        this.observationRegistry = observationRegistry;
    }

    @Override
    public <Erro, Output> Either<Erro, Output> accept(
        final Tipo tipo,
        final String identificador,
        final Supplier<Either<Erro, Output>> operacao
    ) {
        final var observation = Observation
            .createNotStarted(tipo.name().replace("_", "").toLowerCase(Locale.ROOT), this.observationRegistry)
            .lowCardinalityKeyValue("operacao", identificador);

        return observation.observe(() -> operacao.get().peekLeft(erro -> observation.error(new LeftException(erro))));
    }

    private static final class LeftException extends RuntimeException {
        private LeftException(final Object erro) {
            super(erro.toString(), null, false, false);
        }
    }
}
