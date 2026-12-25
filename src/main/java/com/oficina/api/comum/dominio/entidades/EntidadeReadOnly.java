package com.oficina.api.comum.dominio.entidades;

import com.google.errorprone.annotations.CheckReturnValue;
import com.oficina.api.comum.dominio.objetosdevalor.Id;

@CheckReturnValue
public interface EntidadeReadOnly {
    public abstract Id id();
}
