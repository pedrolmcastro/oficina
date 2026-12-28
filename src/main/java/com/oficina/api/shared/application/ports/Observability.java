package com.oficina.api.shared.application.ports;

import com.google.errorprone.annotations.CheckReturnValue;
import io.vavr.control.Either;
import java.util.function.Supplier;

@CheckReturnValue
@FunctionalInterface
public interface Observability {
    public static enum Tipo {
        USE_CASE
    }

    public abstract <Erro, Output> Either<Erro, Output> accept(
        final Tipo tipo,
        final String identificador,
        final Supplier<Either<Erro, Output>> operacao
    );
}
