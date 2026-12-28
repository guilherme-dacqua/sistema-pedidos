package br.univates.sistemapedidos.negocio;

import br.univates.barsa.Cpf;
import java.time.LocalDate;

public class Cliente
{
    private Cpf cpf;
    private String nome;
    private LocalDate dataNascimento;
    private String cidade;
    private String uf;

    public Cliente(Cpf cpf, String nome, LocalDate dataNascimento, String cidade, String uf)
    {
        this.cpf = cpf;
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.cidade = cidade;
        this.uf = uf;
    }

    public String getUf()
    {
        return uf;
    }

    public void setUf(String uf)
    {
        this.uf = uf;
    }

    public Cpf getCpf()
    {
        return cpf;
    }

    public void setCpf(Cpf cpf)
    {
        this.cpf = cpf;
    }

    public String getNome()
    {
        return nome;
    }

    public void setNome(String nome)
    {
        this.nome = nome;
    }

    public LocalDate getDataNascimento()
    {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento)
    {
        this.dataNascimento = dataNascimento;
    }

    public String getCidade()
    {
        return cidade;
    }

    public void setCidade(String cidade)
    {
        this.cidade = cidade;
    }

    @Override
    public String toString() {
        return this.getNome();
    }
    
}
