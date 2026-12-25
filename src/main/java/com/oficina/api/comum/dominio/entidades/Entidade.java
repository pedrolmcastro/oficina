package com.oficina.api.comum.dominio.entidades;

import com.google.errorprone.annotations.CheckReturnValue;
import com.oficina.api.comum.dominio.objetosdevalor.Id;

@CheckReturnValue
public abstract class Entidade implements EntidadeReadOnly {
    private final Id id;

    protected Entidade() {
        this(Id.Factory.DEFAULT.criar());
    }

    protected Entidade(final Id id) {
        this.id = id;
    }

    @Override
    public final Id id() {
        return this.id;
    }

    @Override
    public final boolean equals(final Object outro) {
        return outro instanceof Entidade entidade && this.id.equals(entidade.id);
    }

    @Override
    public final int hashCode() {
        return this.id.hashCode();
    }
}
