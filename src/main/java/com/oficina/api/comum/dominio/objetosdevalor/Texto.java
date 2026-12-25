package com.oficina.api.comum.dominio.objetosdevalor;

import com.google.errorprone.annotations.CheckReturnValue;
import com.ibm.icu.text.Normalizer2;
import com.ibm.icu.text.UnicodeSet;
import io.vavr.control.Either;

@CheckReturnValue
public final class Texto implements Comparable<Texto> {
    private final String valor;

    private Texto(final String valor) {
        this.valor = valor;
    }

    public static Either<Erro, Texto> de(final String valor) {
        if (Erro.Encoding.SURROGATES.containsSome(valor)) {
            return Either.left(new Erro.Encoding());
        }

        if (!Erro.Normalizacao.NORMALIZADOR.isNormalized(valor)) {
            return Either.left(new Erro.Normalizacao());
        }

        {
            final var indice = Erro.CodePointNaoAtribuido.NAO_ATRIBUIDOS
                .span(valor, UnicodeSet.SpanCondition.NOT_CONTAINED);

            if (indice < valor.length()) {
                return Either.left(new Erro.CodePointNaoAtribuido(valor.codePointAt(indice)));
            }
        }

        return Either.right(new Texto(valor));
    }

    public static Either<Erro, Texto> normalizar(final String valor) {
        return de(Erro.Normalizacao.NORMALIZADOR.normalize(valor));
    }

    @Override
    public int compareTo(final Texto outro) {
        return this.valor.compareTo(outro.valor);
    }

    @Override
    public boolean equals(final Object outro) {
        return outro instanceof Texto texto && this.valor.equals(texto.valor);
    }

    @Override
    public int hashCode() {
        return this.valor.hashCode();
    }

    @Override
    public String toString() {
        return this.valor;
    }

    public String valor() {
        return this.valor;
    }

    public int tamanho() {
        return this.valor.codePointCount(0, this.valor.length());
    }

    public static sealed interface Erro {
        public static record CodePointNaoAtribuido(int codePoint) implements Erro {
            private static final UnicodeSet NAO_ATRIBUIDOS = new UnicodeSet("[:Cn:]").freeze();
        }

        public static record Encoding() implements Erro {
            private static final UnicodeSet SURROGATES = new UnicodeSet("[:Cs:]").freeze();
        }

        public static record Normalizacao() implements Erro {
            private static final Normalizer2 NORMALIZADOR = Normalizer2.getNFCInstance();
        }
    }
}
