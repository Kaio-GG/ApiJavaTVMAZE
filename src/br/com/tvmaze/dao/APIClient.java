package br.com.tvmaze.dao;

import br.com.tvmaze.model.Episodio;
import br.com.tvmaze.model.Pessoa;
import br.com.tvmaze.model.Serie;
import com.google.gson.*;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class APIClient {

    private static final String BASE_URL = "https://api.tvmaze.com";
    private static final Gson gson = new Gson();

    public static List<Serie> buscarSeriesPorNome(String nome) {
        List<Serie> series = new ArrayList<>();

        try {
            String query = nome.replace(" ", "+");
            URL url = new URL(BASE_URL + "/search/shows?q=" + query);

            HttpURLConnection conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("GET");
            conexao.setRequestProperty("Accept", "application/json");

            BufferedReader br = new BufferedReader(new InputStreamReader(conexao.getInputStream()));
            StringBuilder resposta = new StringBuilder();
            String linha;
            while ((linha = br.readLine()) != null) resposta.append(linha);
            br.close();
            conexao.disconnect();

            JsonArray resultados = JsonParser.parseString(resposta.toString()).getAsJsonArray();

            for (JsonElement elemento : resultados) {
                JsonObject showObj = elemento.getAsJsonObject().getAsJsonObject("show");

                Serie s = new Serie();
                s.setExternalId(showObj.get("id").getAsInt());
                s.setNome(getAsStringSafe(showObj, "name"));
                s.setLinguagem(getAsStringSafe(showObj, "language"));
                s.setStatus(getAsStringSafe(showObj, "status"));
                s.setSinopse(limparHTML(getAsStringSafe(showObj, "summary")));
                s.setNota(getRatingSafe(showObj));

                String estreiaStr = getAsStringSafe(showObj, "premiered");
                s.setDataEstreia(estreiaStr != null ? LocalDate.parse(estreiaStr) : null);

                String fimStr = getAsStringSafe(showObj, "ended");
                s.setDataFim(fimStr != null ? LocalDate.parse(fimStr) : null);

                // 🎭 Gêneros
                if (showObj.has("genres") && showObj.get("genres").isJsonArray()) {
                    JsonArray generosArr = showObj.getAsJsonArray("genres");
                    for (JsonElement g : generosArr) {
                        s.addGenero(g.getAsString());
                    }
                }

                series.add(s);
            }

        } catch (Exception e) {
            System.err.println("⚠ Erro ao buscar séries: " + e.getMessage());
        }

        return series;
    }

    public static List<Episodio> buscarEpisodios(int idSerie) {
        List<Episodio> episodios = new ArrayList<>();

        try {
            URL url = new URL(BASE_URL + "/shows/" + idSerie + "/episodes");
            HttpURLConnection conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("GET");
            conexao.setRequestProperty("Accept", "application/json");

            BufferedReader br = new BufferedReader(new InputStreamReader(conexao.getInputStream()));
            StringBuilder resposta = new StringBuilder();
            String linha;
            while ((linha = br.readLine()) != null) resposta.append(linha);
            br.close();
            conexao.disconnect();

            JsonArray resultados = JsonParser.parseString(resposta.toString()).getAsJsonArray();

            for (JsonElement elemento : resultados) {
                JsonObject epObj = elemento.getAsJsonObject();
                Episodio e = new Episodio();

                e.setExternalId(epObj.get("id").getAsInt());
                e.setTemporada(epObj.get("season").getAsInt());
                e.setNumero(epObj.get("number").getAsInt());
                e.setNome(getAsStringSafe(epObj, "name"));

                String airdateStr = getAsStringSafe(epObj, "airdate");
                e.setDataExibicao(airdateStr != null ? LocalDate.parse(airdateStr) : null);

                e.setDuracao(epObj.has("runtime") && !epObj.get("runtime").isJsonNull()
                        ? epObj.get("runtime").getAsInt()
                        : 0);

                episodios.add(e);
            }

        } catch (Exception e) {
            System.err.println("⚠ Erro ao buscar episódios: " + e.getMessage());
        }

        return episodios;
    }

    public static List<Pessoa> buscarElenco(int idSerie) {
        List<Pessoa> elenco = new ArrayList<>();

        try {
            URL url = new URL(BASE_URL + "/shows/" + idSerie + "/cast");
            HttpURLConnection conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("GET");
            conexao.setRequestProperty("Accept", "application/json");

            BufferedReader br = new BufferedReader(new InputStreamReader(conexao.getInputStream()));
            StringBuilder resposta = new StringBuilder();
            String linha;
            while ((linha = br.readLine()) != null) resposta.append(linha);
            br.close();
            conexao.disconnect();

            JsonArray resultados = JsonParser.parseString(resposta.toString()).getAsJsonArray();

            for (JsonElement elemento : resultados) {
                JsonObject pessoaObj = elemento.getAsJsonObject().getAsJsonObject("person");
                JsonObject personagemObj = elemento.getAsJsonObject().getAsJsonObject("character");

                Pessoa p = new Pessoa();
                p.setExternalId(pessoaObj.get("id").getAsInt());
                p.setNome(getAsStringSafe(pessoaObj, "name"));
                p.setPais(pessoaObj.has("country") && !pessoaObj.get("country").isJsonNull()
                        ? pessoaObj.getAsJsonObject("country").get("name").getAsString()
                        : "Desconhecido");

                String nascStr = getAsStringSafe(pessoaObj, "birthday");
                p.setDataNascimento(nascStr != null ? LocalDate.parse(nascStr) : null);

                // personagem
                p.setPersonagem(getAsStringSafe(personagemObj, "name"));

                elenco.add(p);
            }

        } catch (Exception e) {
            System.err.println("⚠ Erro ao buscar elenco: " + e.getMessage());
        }

        return elenco;
    }

     private static String getAsStringSafe(JsonObject obj, String field) {
        return (obj.has(field) && !obj.get(field).isJsonNull())
                ? obj.get(field).getAsString()
                : null;
    }

    private static double getRatingSafe(JsonObject obj) {
        if (obj.has("rating") && obj.get("rating").isJsonObject()) {
            JsonObject rating = obj.getAsJsonObject("rating");
            if (rating.has("average") && !rating.get("average").isJsonNull()) {
                return rating.get("average").getAsDouble();
            }
        }
        return 0.0;
    }

    private static String limparHTML(String texto) {
        return texto == null ? null : texto.replaceAll("<[^>]*>", "");
    }
}
