package com.oficina.api;

import com.oficina.api.comum.util.Resultado;
import org.assertj.core.api.InstanceOfAssertFactory;
import org.assertj.core.api.ObjectAssert;
import static org.assertj.core.api.Assertions.assertThat;

public final class ResultadoInstanceOfAssertFactory {
    private ResultadoInstanceOfAssertFactory() {}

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
}
