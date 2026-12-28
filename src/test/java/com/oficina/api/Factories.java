package com.oficina.api;

import com.oficina.api.modules.clientes.domain.valueobjects.Documento;
import com.oficina.api.modules.clientes.domain.valueobjects.EnderecoEmail;
import com.oficina.api.modules.clientes.domain.valueobjects.Nome;
import com.oficina.api.shared.domain.valueobjects.Id;
import com.oficina.api.shared.domain.valueobjects.Texto;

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
