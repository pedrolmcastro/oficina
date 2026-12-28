package com.oficina.api;

import io.vavr.control.Either;
import org.assertj.core.api.InstanceOfAssertFactory;
import org.assertj.core.api.ObjectAssert;
import static org.assertj.core.api.Assertions.assertThat;

public final class InstanceOfAssertFactories {
    private InstanceOfAssertFactories() {}

    @SuppressWarnings(value = { "rawtypes", "unchecked" })
    public static <E> InstanceOfAssertFactory<Either.Left, ObjectAssert<Either.Left<E, ?>>> left(final Class<E> tipo) {
        return new InstanceOfAssertFactory<>(Either.Left.class, erro -> {
            assertThat(erro.getLeft()).isInstanceOf(tipo);
            return new ObjectAssert<>(erro);
        });
    }

    @SuppressWarnings(value = { "rawtypes", "unchecked" })
    public static <T> InstanceOfAssertFactory<Either.Right, ObjectAssert<Either.Right<?, T>>> right(
        final Class<T> tipo
    ) {
        return new InstanceOfAssertFactory<>(Either.Right.class, ok -> {
            assertThat(ok.get()).isInstanceOf(tipo);
            return new ObjectAssert<>(ok);
        });
    }
}
