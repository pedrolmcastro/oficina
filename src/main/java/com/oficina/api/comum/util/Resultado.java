package com.oficina.api.comum.util;

import com.google.errorprone.annotations.CheckReturnValue;

@CheckReturnValue
public sealed interface Resultado<T, E> { // NOSONAR java:S2326 - False positive
    public static final record Ok<T, E>(T valor) implements Resultado<T, E> {}

    public static final record Erro<T, E>(E valor) implements Resultado<T, E> {}
}
