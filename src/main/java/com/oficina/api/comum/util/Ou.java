package com.oficina.api.comum.util;

import com.google.errorprone.annotations.CheckReturnValue;

@CheckReturnValue
public sealed interface Ou<T, U> { // NOSONAR java:S2326 - False positive
    public static final record Primeiro<T, U>(T valor) implements Ou<T, U> {}

    public static final record Segundo<T, U>(U valor) implements Ou<T, U> {}
}
