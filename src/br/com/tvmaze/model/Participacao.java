package br.com.tvmaze.model;

public class Participacao {
    private int id;
    private int serieExternalId;
    private int pessoaExternalId;
    private String personagem;

    public Participacao() {
    }

    public Participacao(int serieExternalId, int pessoaExternalId, String personagem) {
        this.serieExternalId = serieExternalId;
        this.pessoaExternalId = pessoaExternalId;
        this.personagem = personagem;
    }

    // Getters / Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSerieExternalId() {
        return serieExternalId;
    }

    public void setSerieExternalId(int serieExternalId) {
        this.serieExternalId = serieExternalId;
    }

    public int getPessoaExternalId() {
        return pessoaExternalId;
    }

    public void setPessoaExternalId(int pessoaExternalId) {
        this.pessoaExternalId = pessoaExternalId;
    }

    public String getPersonagem() {
        return personagem;
    }

    public void setPersonagem(String personagem) {
        this.personagem = personagem;
    }

    @Override
    public String toString() {
        return "Participacao{serie=" + serieExternalId + ", pessoa=" + pessoaExternalId + ", personagem='" + personagem + "'}";
    }
}
