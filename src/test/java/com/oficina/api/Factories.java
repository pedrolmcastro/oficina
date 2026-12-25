package com.oficina.api;

import com.oficina.api.comum.dominio.objetosdevalor.Id;
import com.oficina.api.comum.dominio.objetosdevalor.Texto;
import com.oficina.api.modulos.clientes.dominio.objetosdevalor.Documento;
import com.oficina.api.modulos.clientes.dominio.objetosdevalor.Nome;
import static com.oficina.api.Util.extrair;

public final class Factories {
    private Factories() {}

    public static Documento documento(final String valor) {
        return extrair(Documento.de(valor));
    }

    public static Id id(final String valor) {
        return extrair(Id.de(valor));
    }

    public static Nome nome(final String valor) {
        return extrair(Nome.de(valor));
    }

    public static Texto texto(final String valor) {
        return extrair(Texto.de(valor));
    }
}
