package com.oficina.api;

import com.oficina.api.comum.util.Resultado;

public final class Util {
    private Util() {}

    public static <T> T extrair(final Resultado<T, ?> resultado) {
        return switch (resultado) {
            case Resultado.Ok(var ok) -> ok;
            case Resultado.Erro(var erro) -> throw new AssertionError(erro);
        };
    }
}
