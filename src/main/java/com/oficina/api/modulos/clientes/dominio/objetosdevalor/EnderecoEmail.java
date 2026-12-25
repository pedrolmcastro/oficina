package com.oficina.api.modulos.clientes.dominio.objetosdevalor;

import com.google.errorprone.annotations.CheckReturnValue;
import io.vavr.control.Either;
import org.apache.commons.validator.routines.EmailValidator;

@CheckReturnValue
public final class EnderecoEmail implements Comparable<EnderecoEmail> {
    private final String valor;

    private EnderecoEmail(final String valor) {
        this.valor = valor;
    }

    public static Either<Erro, EnderecoEmail> de(final String valor) {
        if (!Erro.Formatacao.VALIDADOR.isValid(valor)) {
            return Either.left(new Erro.Formatacao());
        }

        return Either.right(new EnderecoEmail(valor));
    }

    @Override
    public int compareTo(final EnderecoEmail outro) {
        return this.valor.compareTo(outro.valor);
    }

    @Override
    public boolean equals(final Object outro) {
        return outro instanceof EnderecoEmail email && this.valor.equals(email.valor);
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

    public static sealed interface Erro {
        public static record Formatacao() implements Erro {
            private static final EmailValidator VALIDADOR = EmailValidator.getInstance();
        }
    }
}
