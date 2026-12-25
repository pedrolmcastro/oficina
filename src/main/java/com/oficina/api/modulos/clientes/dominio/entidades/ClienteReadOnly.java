package com.oficina.api.modulos.clientes.dominio.entidades;

import com.oficina.api.comum.dominio.entidades.EntidadeReadOnly;
import com.oficina.api.modulos.clientes.dominio.objetosdevalor.Documento;
import com.oficina.api.modulos.clientes.dominio.objetosdevalor.EnderecoEmail;
import com.oficina.api.modulos.clientes.dominio.objetosdevalor.Nome;

public interface ClienteReadOnly extends EntidadeReadOnly {
    public abstract Documento documento();

    public abstract EnderecoEmail enderecoEmail();

    public abstract Nome nome();
}
