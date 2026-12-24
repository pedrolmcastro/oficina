package com.oficina.api.modulos.clientes.dominio.objetosdevalor;

import com.google.errorprone.annotations.CheckReturnValue;
import com.ibm.icu.text.UnicodeSet;
import com.oficina.api.comum.dominio.objetosdevalor.Texto;
import com.oficina.api.comum.util.Ou;
import com.oficina.api.comum.util.Resultado;

@CheckReturnValue
public final class Nome implements Comparable<Nome> {
    private final Texto texto;

    public Nome(final Nome outro) {
        this(outro.texto);
    }

    private Nome(final Texto texto) {
        this.texto = texto;
    }

    public static Resultado<Nome, Erro> de(final Texto texto) {
        final var valor = texto.valor();

        {
            final var tamanho = texto.tamanho();

            if (tamanho > Erro.MuitoLongo.MAXIMO) {
                return new Resultado.Erro<>(new Erro.MuitoLongo(tamanho));
            }
        }

        {
            final var indice = Erro.CodePointProibido.PERMITIDOS.span(valor, UnicodeSet.SpanCondition.CONTAINED);

            if (indice < valor.length()) {
                return new Resultado.Erro<>(new Erro.CodePointProibido(valor.codePointAt(indice)));
            }
        }

        if (!Erro.SemConteudo.REQUERIDOS.containsSome(valor)) {
            return new Resultado.Erro<>(new Erro.SemConteudo());
        }

        return new Resultado.Ok<>(new Nome(texto));
    }

    public static Resultado<Nome, Ou<Texto.Erro, Erro>> de(final String valor) {
        return Texto.de(valor).encadear(Nome::de);
    }

    @Override
    public int compareTo(final Nome outro) {
        return this.texto.compareTo(outro.texto);
    }

    @Override
    public boolean equals(final Object outro) {
        return outro instanceof Nome nome && this.texto.equals(nome.texto);
    }

    @Override
    public int hashCode() {
        return this.texto.hashCode();
    }

    @Override
    public String toString() {
        return "*";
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
