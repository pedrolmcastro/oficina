package com.oficina.api;

import com.oficina.api.comum.dominio.objetosdevalor.Id;
import static com.oficina.api.Util.extrair;

public final class Fixtures {
    private Fixtures() {}

    public static final class Ids {
        public static final Id MENOR = extrair(Id.de("00000000-0000-7000-8000-000000000000"));
        public static final Id MAIOR = extrair(Id.de("FFFFFFFF-FFFF-7FFF-BFFF-FFFFFFFFFFFF"));

        private Ids() {}
    }
}
