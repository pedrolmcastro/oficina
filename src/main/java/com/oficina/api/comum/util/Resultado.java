package com.oficina.api.comum.util;

import com.google.errorprone.annotations.CheckReturnValue;
import java.util.function.Function;

@CheckReturnValue
public sealed interface Resultado<T, E> { // NOSONAR java:S2326 - False positive
    public default <U, F> Resultado<U, Ou<E, F>> encadear(
        final Function<? super T, ? extends Resultado<U, F>> transformacao
    ) {
        return switch (this) {
            case Erro(var erro) -> new Erro<>(new Ou.Primeiro<>(erro));
            case Ok(var valor) -> switch (transformacao.apply(valor)) {
                case Ok(var resultado) -> new Ok<>(resultado);
                case Erro(var erro) -> new Erro<>(new Ou.Segundo<>(erro));
            };
        };
    }

    public static final record Ok<T, E>(T valor) implements Resultado<T, E> {}

    public static final record Erro<T, E>(E valor) implements Resultado<T, E> {}
}
