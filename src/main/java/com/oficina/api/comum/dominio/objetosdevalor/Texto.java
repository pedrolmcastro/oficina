package com.oficina.api.comum.dominio.objetosdevalor;

import com.google.errorprone.annotations.CheckReturnValue;
import com.ibm.icu.text.Normalizer2;
import com.ibm.icu.text.UnicodeSet;
import com.oficina.api.comum.util.Resultado;

@CheckReturnValue
public final class Texto implements Comparable<Texto> {
    private static final UnicodeSet NAO_ATRIBUIDOS = new UnicodeSet("[:Unassigned:]").freeze();
    private static final Normalizer2 NORMALIZADOR = Normalizer2.getNFCInstance();
    private static final UnicodeSet SURROGATES = new UnicodeSet("[:Surrogate:]").freeze();

    private final String valor;

    public Texto(final Texto outro) {
        this(outro.valor);
    }

    private Texto(final String valor) {
        this.valor = valor;
    }

    public static Resultado<Texto, Erro> de(final String valor) {
        if (SURROGATES.containsSome(valor)) {
            return new Resultado.Erro<>(new Erro.Encoding());
        }

        if (!NORMALIZADOR.isNormalized(valor)) {
            return new Resultado.Erro<>(new Erro.Normalizacao());
        }

        {
            final var indice = NAO_ATRIBUIDOS.span(valor, UnicodeSet.SpanCondition.NOT_CONTAINED);

            if (indice < valor.length()) {
                return new Resultado.Erro<>(new Erro.CodePointNaoAtribuido(valor.codePointAt(indice)));
            }
        }

        return new Resultado.Ok<>(new Texto(valor));
    }

    public static Resultado<Texto, Erro> normalizar(final String valor) {
        return de(NORMALIZADOR.normalize(valor));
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

    public int tamanhoCodePoints() {
        return this.valor.codePointCount(0, this.valor.length());
    }

    public int tamanhoCodeUnits() {
        return this.valor.length();
    }

    public static sealed interface Erro {
        public static record CodePointNaoAtribuido(int codePoint) implements Erro {}

        public static record Encoding() implements Erro {}

        public static record Normalizacao() implements Erro {}
    }
}
