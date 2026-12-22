package com.oficina.api;

import com.oficina.api.comum.dominio.objetosdevalor.Id;
import com.oficina.api.comum.dominio.objetosdevalor.Texto;
import static com.oficina.api.Util.extrair;

public final class Factories {
    private Factories() {}

    public static Id id(final String valor) {
        return extrair(Id.de(valor));
    }

    public static Texto texto(final String valor) {
        return extrair(Texto.de(valor));
    }
}
