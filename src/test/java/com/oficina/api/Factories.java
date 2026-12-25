package com.oficina.api;

import com.oficina.api.comum.dominio.objetosdevalor.Id;
import com.oficina.api.comum.dominio.objetosdevalor.Texto;
import com.oficina.api.modulos.clientes.dominio.objetosdevalor.Documento;
import com.oficina.api.modulos.clientes.dominio.objetosdevalor.EnderecoEmail;
import com.oficina.api.modulos.clientes.dominio.objetosdevalor.Nome;

public final class Factories {
    private Factories() {}

    public static Documento documento(final String valor) {
        return Documento.de(valor).get();
    }

    public static EnderecoEmail enderecoEmail(final String valor) {
        return EnderecoEmail.de(valor).get();
    }

    public static Id id(final String valor) {
        return Id.de(valor).get();
    }

    public static Nome nome(final String valor) {
        return Nome.de(valor).get();
    }

    public static Texto texto(final String valor) {
        return Texto.de(valor).get();
    }
}
