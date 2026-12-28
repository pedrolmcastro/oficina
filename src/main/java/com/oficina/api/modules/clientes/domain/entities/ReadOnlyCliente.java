package com.oficina.api.modules.clientes.domain.entities;

import com.google.errorprone.annotations.CheckReturnValue;
import com.oficina.api.modules.clientes.domain.valueobjects.Documento;
import com.oficina.api.modules.clientes.domain.valueobjects.EnderecoEmail;
import com.oficina.api.modules.clientes.domain.valueobjects.Nome;
import com.oficina.api.shared.domain.entities.ReadOnlyEntity;

@CheckReturnValue
public sealed interface ReadOnlyCliente extends ReadOnlyEntity permits Cliente {
    public abstract Documento documento();

    public abstract EnderecoEmail enderecoEmail();

    public abstract Nome nome();
}
