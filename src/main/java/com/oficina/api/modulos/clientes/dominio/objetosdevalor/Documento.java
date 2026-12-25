package com.oficina.api.modulos.clientes.dominio.objetosdevalor;

import com.google.errorprone.annotations.CheckReturnValue;
import com.oficina.api.comum.util.Constantes;
import com.oficina.api.comum.util.Resultado;
import java.util.stream.IntStream;
import org.apache.commons.lang3.CharUtils;

@CheckReturnValue
public final class Documento implements Comparable<Documento> {
    private final String valor;

    private Documento(final String valor) {
        this.valor = valor;
    }

    public static Resultado<Documento, Erro> de(final String valor) {
        final var tamanho = valor.length();

        if (tamanho != Erro.Tamanho.CNPJ && tamanho != Erro.Tamanho.CPF) {
            return new Resultado.Erro<>(new Erro.Tamanho(valor.length()));
        }

        {
            final var invalido = valor
                .codePoints()
                .filter(codePoint -> !CharUtils.isAsciiNumeric(codePoint))
                .findFirst();

            if (invalido.isPresent()) {
                return new Resultado.Erro<>(new Erro.CodePoint(invalido.getAsInt()));
            }
        }

        if (valor.chars().distinct().count() == 1) {
            return new Resultado.Erro<>(new Erro.DigitosIguais());
        }

        final int pesoMaximo = tamanho == Erro.Tamanho.CNPJ ? 9 : 11;

        {
            final var indice = tamanho - 2;
            final var esperado = verificador(valor.substring(0, indice), pesoMaximo);
            final var recebido = CharUtils.toIntValue(valor.charAt(indice));

            if (esperado != recebido) {
                return new Resultado.Erro<>(new Erro.DigitoVerificador.Primeiro(esperado, recebido));
            }
        }

        {
            final var indice = tamanho - 1;
            final var esperado = verificador(valor.substring(0, indice), pesoMaximo);
            final var recebido = CharUtils.toIntValue(valor.charAt(indice));

            if (esperado != recebido) {
                return new Resultado.Erro<>(new Erro.DigitoVerificador.Segundo(esperado, recebido));
            }
        }

        return new Resultado.Ok<>(new Documento(valor));
    }

    @Override
    public int compareTo(final Documento outro) {
        return this.valor.compareTo(outro.valor);
    }

    @Override
    public boolean equals(final Object outro) {
        return outro instanceof Documento documento && this.valor.equals(documento.valor);
    }

    @Override
    public int hashCode() {
        return this.valor.hashCode();
    }

    @Override
    public String toString() {
        return Constantes.CENSURADO;
    }

    public static sealed interface Erro {
        public static record CodePoint(int codePoint) implements Erro {}

        public static sealed interface DigitoVerificador extends Erro {
            public abstract int esperado();

            public abstract int recebido();

            public static record Primeiro(int esperado, int recebido) implements DigitoVerificador {}

            public static record Segundo(int esperado, int recebido) implements DigitoVerificador {}
        }

        public static record DigitosIguais() implements Erro {}

        public static record Tamanho(int tamanho) implements Erro {
            public static final int CNPJ = 14;
            public static final int CPF = 11;
        }
    }

    private static int verificador(final String digitos, final int pesoMaximo) {
        final var tamanho = digitos.length();

        final var soma = IntStream
            .range(0, tamanho)
            .map(i -> CharUtils.toIntValue(digitos.charAt(i)) * (2 + (tamanho - 1 - i) % (pesoMaximo - 1)))
            .sum();

        final var resto = soma % 11;
        return resto < 2 ? 0 : (11 - resto);
    }
}
