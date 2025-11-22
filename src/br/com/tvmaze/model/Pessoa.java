package br.com.tvmaze.model;

import java.time.LocalDate;

public class Pessoa {
    private int id;
    private int externalId; // id da API TVMaze
    private String nome;
    private String pais;
    private LocalDate dataNascimento;

    private String personagem;

    public Pessoa() {}

    public Pessoa(int externalId, String nome, String pais, LocalDate dataNascimento, String personagem) {
        this.externalId = externalId;
        this.nome = nome;
        this.pais = pais;
        this.dataNascimento = dataNascimento;
        this.personagem = personagem;
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getExternalId() {
        return externalId;
    }

    public void setExternalId(int externalId) {
        this.externalId = externalId;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getPersonagem() {
        return personagem;
    }

    public void setPersonagem(String personagem) {
        this.personagem = personagem;
    }

    @Override
    public String toString() {
        return "Pessoa{externalId=" + externalId +
                ", nome='" + nome + '\'' +
                ", país='" + pais + '\'' +
                ", personagem='" + personagem + '\'' +
                '}';
    }
}
