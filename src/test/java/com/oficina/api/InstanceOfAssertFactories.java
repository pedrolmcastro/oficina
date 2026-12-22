package com.oficina.api;

import com.oficina.api.comum.util.Ou;
import com.oficina.api.comum.util.Resultado;
import org.assertj.core.api.InstanceOfAssertFactory;
import org.assertj.core.api.ObjectAssert;
import static org.assertj.core.api.Assertions.assertThat;

public final class InstanceOfAssertFactories {
    private InstanceOfAssertFactories() {}

    @SuppressWarnings(value = { "rawtypes", "unchecked" })
    public static <E> InstanceOfAssertFactory<Resultado.Erro, ObjectAssert<Resultado.Erro<?, E>>> erro(
        final Class<E> tipo
    ) {
        return new InstanceOfAssertFactory<>(Resultado.Erro.class, erro -> {
            assertThat(erro.valor()).isInstanceOf(tipo);
            return assertThat(erro);
        });
    }

    @SuppressWarnings(value = { "rawtypes", "unchecked" })
    public static <T> InstanceOfAssertFactory<Resultado.Ok, ObjectAssert<Resultado.Ok<T, ?>>> ok(final Class<T> tipo) {
        return new InstanceOfAssertFactory<>(Resultado.Ok.class, ok -> {
            assertThat(ok.valor()).isInstanceOf(tipo);
            return assertThat(ok);
        });
    }

    @SuppressWarnings(value = { "rawtypes", "unchecked" })
    public static <T> InstanceOfAssertFactory<Ou.Primeiro, ObjectAssert<Ou.Primeiro<T, ?>>> primeiro(
        final Class<T> tipo
    ) {
        return new InstanceOfAssertFactory<>(Ou.Primeiro.class, primeiro -> {
            assertThat(primeiro.valor()).isInstanceOf(tipo);
            return assertThat(primeiro);
        });
    }

    @SuppressWarnings(value = { "rawtypes", "unchecked" })
    public static <U> InstanceOfAssertFactory<Ou.Segundo, ObjectAssert<Ou.Segundo<?, U>>> segundo(final Class<U> tipo) {
        return new InstanceOfAssertFactory<>(Ou.Segundo.class, segundo -> {
            assertThat(segundo.valor()).isInstanceOf(tipo);
            return assertThat(segundo);
        });
    }
}
