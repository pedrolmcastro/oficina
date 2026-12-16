package com.oficina.api.comum.dominio.objetosdevalor;

import com.google.errorprone.annotations.CheckReturnValue;
import com.oficina.api.comum.util.Resultado;
import java.time.Clock;
import java.util.UUID;
import java.util.regex.Pattern;

@CheckReturnValue
public final class Id implements Comparable<Id> {
    private static final Pattern REGEX = Pattern
        .compile("[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}");

    private final UUID valor;

    public Id(final Id outro) {
        this(outro.valor);
    }

    private Id(final UUID valor) {
        this.valor = valor;
    }

    public static Resultado<Id, Erro> de(final UUID valor) {
        final var variante = valor.variant();

        if (variante != 2) {
            return new Resultado.Erro<>(new Erro.VarianteInvalida(variante));
        }

        final var versao = valor.version();

        if (versao != 7) {
            return new Resultado.Erro<>(new Erro.VersaoInvalida(versao));
        }

        return new Resultado.Ok<>(new Id(valor));
    }

    public static Resultado<Id, Erro> de(final String valor) {
        if (!REGEX.matcher(valor).matches()) {
            return new Resultado.Erro<>(new Erro.FormatoInvalido());
        }

        return de(UUID.fromString(valor));
    }

    public UUID valor() {
        return this.valor;
    }

    @Override
    public int compareTo(final Id outro) {
        final int significativo = Long
            .compareUnsigned(this.valor.getMostSignificantBits(), outro.valor.getMostSignificantBits());
        return significativo == 0
            ? Long.compareUnsigned(this.valor.getLeastSignificantBits(), outro.valor.getLeastSignificantBits())
            : significativo;
    }

    @Override
    public boolean equals(final Object outro) {
        return outro instanceof Id id && this.valor.equals(id.valor);
    }

    @Override
    public int hashCode() {
        return this.valor.hashCode();
    }

    @Override
    public String toString() {
        return this.valor.toString();
    }

    public static final class Fabrica {
        public static final Fabrica PADRAO = new Fabrica(Clock.systemUTC());

        private final Clock relogio;

        public Fabrica(final Clock relogio) {
            this.relogio = relogio;
        }

        public Id criar() {
            return new Id(UUID.ofEpochMillis(relogio.millis()));
        }
    }

    public static sealed interface Erro {
        public static record FormatoInvalido() implements Erro {}

        public static record VarianteInvalida(int variante) implements Erro {}

        public static record VersaoInvalida(int versao) implements Erro {}
    }
}
