package com.oficina.api.modules.clientes.domain.valueobjects;

import com.google.errorprone.annotations.CheckReturnValue;
import com.ibm.icu.text.UnicodeSet;
import com.oficina.api.shared.domain.valueobjects.Redacted;
import com.oficina.api.shared.domain.valueobjects.Texto;
import io.vavr.control.Either;

@CheckReturnValue
public final class Nome extends Redacted implements Comparable<Nome> {
    private final Texto texto;

    private Nome(final Texto texto) {
        this.texto = texto;
    }

    public static Either<Erro, Nome> de(final Texto texto) {
        final var valor = texto.valor();

        {
            final var tamanho = texto.tamanho();

            if (tamanho > Erro.MuitoLongo.MAXIMO) {
                return Either.left(new Erro.MuitoLongo(tamanho));
            }
        }

        {
            final var indice = Erro.CodePointProibido.PERMITIDOS.span(valor, UnicodeSet.SpanCondition.CONTAINED);

            if (indice < valor.length()) {
                return Either.left(new Erro.CodePointProibido(valor.codePointAt(indice)));
            }
        }

        if (!Erro.SemConteudo.REQUERIDOS.containsSome(valor)) {
            return Either.left(new Erro.SemConteudo());
        }

        return Either.right(new Nome(texto));
    }

    public static Either<Either<Texto.Erro, Erro>, Nome> de(final String valor) {
        final var resultado = Texto.de(valor).<Either<Texto.Erro, Erro>>mapLeft(Either::left);
        return resultado.flatMap(texto -> Nome.de(texto).mapLeft(Either::right));
    }

    @Override
    public int compareTo(final Nome outro) {
        return this.texto.compareTo(outro.texto);
    }

    @Override
    public boolean equals(final Object object) {
        return object instanceof Nome nome && this.texto.equals(nome.texto);
    }

    @Override
    public int hashCode() {
        return this.texto.hashCode();
    }

    public Texto texto() {
        return this.texto;
    }

    public String valor() {
        return this.texto.valor();
    }

    public static sealed interface Erro {
        public static record CodePointProibido(int codePoint) implements Erro {
            private static final UnicodeSet PERMITIDOS = new UnicodeSet(
                "[[:L:][:M:][:N:][:P:][:S:][:Zs:]\\u200C\\u200D\\u200E\\u200F\\u061C]"
            ).freeze();
        }

        public static record MuitoLongo(int tamanho) implements Erro {
            public static final int MAXIMO = 1024;
        }

        public static record SemConteudo() implements Erro {
            private static final UnicodeSet REQUERIDOS = new UnicodeSet("[[:L:][:N:]]").freeze();
        }
    }
}
