package com.oficina.api.comum.adaptadores.saida;

import com.google.errorprone.annotations.CheckReturnValue;
import com.oficina.api.comum.aplicacao.portas.saida.Telemetria;
import io.micrometer.observation.Observation;
import io.micrometer.observation.ObservationRegistry;
import io.vavr.control.Either;
import java.util.Locale;
import java.util.function.Supplier;

@CheckReturnValue
public final class TelemetriaMicrometer implements Telemetria {
    private final ObservationRegistry observationRegistry;

    public TelemetriaMicrometer(final ObservationRegistry observationRegistry) {
        this.observationRegistry = observationRegistry;
    }

    @Override
    public <Erro, Output> Either<Erro, Output> observar(
        final Tipo tipo,
        final String identificador,
        final Supplier<Either<Erro, Output>> operacao
    ) {
        final var observation = Observation
            .createNotStarted(tipo.name().replace("_", "").toLowerCase(Locale.ROOT), this.observationRegistry)
            .lowCardinalityKeyValue("operacao", identificador);

        return observation.observe(() -> operacao.get().peekLeft(erro -> observation.error(new ErroException(erro))));
    }

    private static final class ErroException extends RuntimeException {
        private ErroException(final Object erro) {
            super(erro.toString(), null, false, false);
        }
    }
}
