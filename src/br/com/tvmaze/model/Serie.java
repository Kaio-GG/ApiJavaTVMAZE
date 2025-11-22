package br.com.tvmaze.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Serie {

    private int id;                 // ID gerado no banco
    private int externalId;         // ID da API TVMaze
    private String nome;
    private String linguagem;
    private String status;
    private String sinopse;
    private double nota;
    private LocalDate dataEstreia;
    private LocalDate dataFim;

    private List<String> generosNomes = new ArrayList<>();

    public Serie() {}

    public Serie(int externalId, String nome) {
        this.externalId = externalId;
        this.nome = nome;
    }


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

    public String getLinguagem() {
        return linguagem;
    }

    public void setLinguagem(String linguagem) {
        this.linguagem = linguagem;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSinopse() {
        return sinopse;
    }

    public void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public LocalDate getDataEstreia() {
        return dataEstreia;
    }

    public void setDataEstreia(LocalDate dataEstreia) {
        this.dataEstreia = dataEstreia;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }

    // ===================== Gêneros =====================

    public List<String> getGenerosNomes() {
        return generosNomes;
    }

    public void setGenerosNomes(List<String> generosNomes) {
        this.generosNomes = generosNomes;
    }

    // ➕ usado para inserir 1 gênero no objeto antes de salvar no banco
    public void addGenero(String genero) {
        if (!this.generosNomes.contains(genero)) {
            this.generosNomes.add(genero);
        }
    }

    @Override
    public String toString() {
        return "Serie{id=" + id + ", nome='" + nome + "'}";
    }
}
