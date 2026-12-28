package com.oficina.api.modules.clientes.domain.valueobjects;

import com.google.errorprone.annotations.CheckReturnValue;
import com.oficina.api.shared.domain.valueobjects.Redacted;
import io.vavr.control.Either;
import java.util.stream.IntStream;
import org.apache.commons.lang3.CharUtils;

@CheckReturnValue
public final class Documento extends Redacted implements Comparable<Documento> {
    private final String valor;

    private Documento(final String valor) {
        this.valor = valor;
    }

    public static Either<Erro, Documento> de(final String valor) {
        final var tamanho = valor.length();

        if (tamanho != Erro.Tamanho.CNPJ && tamanho != Erro.Tamanho.CPF) {
            return Either.left(new Erro.Tamanho(tamanho));
        }

        {
            final var invalido = valor
                .codePoints()
                .filter(codePoint -> !CharUtils.isAsciiNumeric(codePoint))
                .findFirst();

            if (invalido.isPresent()) {
                return Either.left(new Erro.CodePoint(invalido.getAsInt()));
            }
        }

        if (valor.chars().distinct().count() == 1) {
            return Either.left(new Erro.DigitosIguais());
        }

        final int pesoMaximo = tamanho == Erro.Tamanho.CNPJ ? 9 : 11;

        {
            final var indice = tamanho - 2;
            final var esperado = verificador(valor.substring(0, indice), pesoMaximo);
            final var recebido = CharUtils.toIntValue(valor.charAt(indice));

            if (esperado != recebido) {
                return Either.left(new Erro.DigitoVerificador.Primeiro(esperado, recebido));
            }
        }

        {
            final var indice = tamanho - 1;
            final var esperado = verificador(valor.substring(0, indice), pesoMaximo);
            final var recebido = CharUtils.toIntValue(valor.charAt(indice));

            if (esperado != recebido) {
                return Either.left(new Erro.DigitoVerificador.Segundo(esperado, recebido));
            }
        }

        return Either.right(new Documento(valor));
    }

    @Override
    public int compareTo(final Documento outro) {
        return this.valor.compareTo(outro.valor);
    }

    @Override
    public boolean equals(final Object object) {
        return object instanceof Documento documento && this.valor.equals(documento.valor);
    }

    @Override
    public int hashCode() {
        return this.valor.hashCode();
    }

    public String valor() {
        return this.valor;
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
