package com.oficina.api.comum.aplicacao.portas.saida;

import com.google.errorprone.annotations.CheckReturnValue;
import io.vavr.control.Either;
import java.util.function.Supplier;

@CheckReturnValue
@FunctionalInterface
public interface Telemetria {
    public static enum Tipo {
        CASO_DE_USO
    }

    public abstract <Erro, Output> Either<Erro, Output> observar(
        final Tipo tipo,
        final String identificador,
        final Supplier<Either<Erro, Output>> operacao
    );
}
