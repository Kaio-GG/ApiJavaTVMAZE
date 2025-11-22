package br.com.tvmaze.model;

import java.time.LocalDate;

public class Episodio {
    private int id;
    private int externalId;
    private int serieExternalId;
    private int temporada;
    private int numero;
    private String nome;
    private LocalDate dataExibicao;
    private Integer duracao;

    public Episodio() {
    }

    public Episodio(int externalId, int serieExternalId, int temporada, int numero,
                    String nome, LocalDate dataExibicao, Integer duracao) {
        this.externalId = externalId;
        this.serieExternalId = serieExternalId;
        this.temporada = temporada;
        this.numero = numero;
        this.nome = nome;
        this.dataExibicao = dataExibicao;
        this.duracao = duracao;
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

    public int getSerieExternalId() {
        return serieExternalId;
    }

    public void setSerieExternalId(int serieExternalId) {
        this.serieExternalId = serieExternalId;
    }

    public int getTemporada() {
        return temporada;
    }

    public void setTemporada(int temporada) {
        this.temporada = temporada;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDataExibicao() {
        return dataExibicao;
    }

    public void setDataExibicao(LocalDate dataExibicao) {
        this.dataExibicao = dataExibicao;
    }

    public Integer getDuracao() {
        return duracao;
    }

    public void setDuracao(Integer duracao) {
        this.duracao = duracao;
    }

    @Override
    public String toString() {
        return "Episodio{T" + temporada + "E" + numero + " - '" + nome + "', data=" + dataExibicao + "}";
    }
}
