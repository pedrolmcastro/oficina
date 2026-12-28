package com.oficina.api.modules.clientes.domain.entities;

import com.google.errorprone.annotations.CheckReturnValue;
import com.oficina.api.modules.clientes.domain.valueobjects.Documento;
import com.oficina.api.modules.clientes.domain.valueobjects.EnderecoEmail;
import com.oficina.api.modules.clientes.domain.valueobjects.Nome;
import com.oficina.api.shared.domain.entities.Entity;
import com.oficina.api.shared.domain.valueobjects.Id;

@CheckReturnValue
public final class Cliente extends Entity implements ReadOnlyCliente {
    private Documento documento;
    private EnderecoEmail enderecoEmail;
    private Nome nome;

    private Cliente(final Documento documento, final EnderecoEmail enderecoEmail, final Nome nome) {
        this.documento = documento;
        this.enderecoEmail = enderecoEmail;
        this.nome = nome;
    }

    public Cliente(final Id id, final Documento documento, final EnderecoEmail enderecoEmail, final Nome nome) {
        super(id);
        this.documento = documento;
        this.enderecoEmail = enderecoEmail;
        this.nome = nome;
    }

    public static Cliente criar(final Documento documento, final EnderecoEmail enderecoEmail, final Nome nome) {
        return new Cliente(documento, enderecoEmail, nome);
    }

    @Override
    public Documento documento() {
        return this.documento;
    }

    public void setDocumento(final Documento documento) {
        this.documento = documento;
    }

    @Override
    public EnderecoEmail enderecoEmail() {
        return this.enderecoEmail;
    }

    public void setEnderecoEmail(final EnderecoEmail enderecoEmail) {
        this.enderecoEmail = enderecoEmail;
    }

    @Override
    public Nome nome() {
        return this.nome;
    }

    public void setNome(final Nome nome) {
        this.nome = nome;
    }
}
