package br.com.tvmaze.dao;

import br.com.tvmaze.config.Database;
import br.com.tvmaze.model.Episodio;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EpisodioDAO {

    public void salvar(Episodio ep, int idSerie) {
        String sql = "INSERT INTO tb_episodio (id_externo, id_serie, ds_temporada, ds_numero, nm_nome, dt_exibicao, ds_duracao) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, ep.getExternalId());
            stmt.setInt(2, idSerie); // <----- CORREÇÃO AQUI
            stmt.setInt(3, ep.getTemporada());
            stmt.setInt(4, ep.getNumero());
            stmt.setString(5, ep.getNome());

            if (ep.getDataExibicao() != null)
                stmt.setDate(6, Date.valueOf(ep.getDataExibicao()));
            else
                stmt.setNull(6, Types.DATE);

            stmt.setInt(7, ep.getDuracao());

            stmt.executeUpdate();
            System.out.println("Episódio salvo: " + ep.getNome());

        } catch (SQLException e) {
            System.err.println("Erro ao salvar episódio: " + e.getMessage());
        }
    }

    // ========================= LISTAR POR SÉRIE =========================
    public List<Episodio> listarPorSerie(int idSerie) {
        List<Episodio> episodios = new ArrayList<>();

        String sql = "SELECT * FROM tb_episodio WHERE id_serie = ? ORDER BY ds_temporada, ds_numero";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idSerie);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Episodio ep = new Episodio();
                ep.setId(rs.getInt("id"));
                ep.setExternalId(rs.getInt("id_externo"));
                ep.setTemporada(rs.getInt("ds_temporada"));
                ep.setNumero(rs.getInt("ds_numero"));
                ep.setNome(rs.getString("nm_nome"));

                Date exib = rs.getDate("dt_exibicao");
                ep.setDataExibicao(exib != null ? exib.toLocalDate() : null);

                ep.setDuracao(rs.getInt("ds_duracao"));

                episodios.add(ep);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar episódios: " + e.getMessage());
        }

        return episodios;
    }

    // ========================= DELETAR EPISÓDIOS DE UMA SÉRIE =========================
    public void deletarPorSerie(int idSerie) {
        String sql = "DELETE FROM tb_episodio WHERE id_serie = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idSerie);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Erro ao deletar episódios: " + e.getMessage());
        }
    }
}
