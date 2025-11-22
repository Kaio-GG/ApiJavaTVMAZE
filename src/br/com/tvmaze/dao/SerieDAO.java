package br.com.tvmaze.dao;

import br.com.tvmaze.config.Database;
import br.com.tvmaze.model.Serie;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SerieDAO {

    public int salvar(Serie serie) {
        String sql = "INSERT INTO tb_serie (id_externo, nm_serie, ds_linguagem, status, ds_sinopse, ds_media, dt_estreia, dt_termino) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, serie.getExternalId());
            stmt.setString(2, serie.getNome());
            stmt.setString(3, serie.getLinguagem());
            stmt.setString(4, serie.getStatus());
            stmt.setString(5, serie.getSinopse());
            stmt.setDouble(6, serie.getNota());

            if (serie.getDataEstreia() != null)
                stmt.setDate(7, Date.valueOf(serie.getDataEstreia()));
            else
                stmt.setNull(7, Types.DATE);

            if (serie.getDataFim() != null)
                stmt.setDate(8, Date.valueOf(serie.getDataFim()));
            else
                stmt.setNull(8, Types.DATE);

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                int idGerado = rs.getInt(1);
                serie.setId(idGerado);

                salvarGenerosDaSerie(conn, serie);
                return idGerado;
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Série já existe no banco: " + serie.getNome());
            return obterIdPorExternalId(serie.getExternalId());
        } catch (SQLException e) {
            System.err.println("Erro ao salvar série: " + e.getMessage());
        }

        return -1;
    }

    private void salvarGenerosDaSerie(Connection conn, Serie serie) throws SQLException {
        if (serie.getGenerosNomes() == null || serie.getGenerosNomes().isEmpty())
            return;

        String sqlGenero = "INSERT IGNORE INTO tb_genero (nm_genero) VALUES (?)";
        String sqlRelacao = "INSERT IGNORE INTO tb_serie_genero (id_serie, id_genero) VALUES (?, ?)";

        for (String nomeGenero : serie.getGenerosNomes()) {
            int idGenero = -1;

            try (PreparedStatement stmt = conn.prepareStatement(sqlGenero, Statement.RETURN_GENERATED_KEYS)) {
                stmt.setString(1, nomeGenero);
                stmt.executeUpdate();

                ResultSet rsGen = stmt.getGeneratedKeys();
                if (rsGen.next()) idGenero = rsGen.getInt(1);
            }

            if (idGenero == -1) idGenero = obterIdGeneroPorNome(conn, nomeGenero);

            try (PreparedStatement stmtRel = conn.prepareStatement(sqlRelacao)) {
                stmtRel.setInt(1, serie.getId());
                stmtRel.setInt(2, idGenero);
                stmtRel.executeUpdate();
            }
        }

        System.out.println("Gêneros vinculados à série com sucesso!");
    }

    private int obterIdGeneroPorNome(Connection conn, String genero) throws SQLException {
        String sql = "SELECT id_genero FROM tb_genero WHERE nm_genero = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, genero);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return rs.getInt("id_genero");
        }
        return -1;
    }

    private int obterIdPorExternalId(int externalId) {
        String sql = "SELECT id FROM tb_serie WHERE id_externo = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, externalId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return rs.getInt("id");
        } catch (SQLException e) {
            System.err.println("Erro ao verificar série existente: " + e.getMessage());
        }
        return -1;
    }

    // ========================= LISTAR TODAS =========================
    public List<Serie> listarTodas() {
        List<Serie> series = new ArrayList<>();
        String sql = "SELECT id, id_externo, nm_serie, ds_linguagem, status, ds_sinopse, ds_media, dt_estreia, dt_termino FROM tb_serie";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Serie s = new Serie();
                s.setId(rs.getInt("id"));
                s.setExternalId(rs.getInt("id_externo"));
                s.setNome(rs.getString("nm_serie"));
                s.setLinguagem(rs.getString("ds_linguagem"));
                s.setStatus(rs.getString("status"));
                s.setSinopse(rs.getString("ds_sinopse"));
                s.setNota(rs.getDouble("ds_media"));

                Date estreia = rs.getDate("dt_estreia");
                s.setDataEstreia(estreia != null ? estreia.toLocalDate() : null);

                Date fim = rs.getDate("dt_termino");
                s.setDataFim(fim != null ? fim.toLocalDate() : null);

                series.add(s);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar séries: " + e.getMessage());
        }

        return series;
    }

    public void deletar(int id) {
        String sql = "DELETE FROM tb_serie WHERE id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("🗑 Série deletada com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao deletar série: " + e.getMessage());
        }
    }

    // ========================= ATUALIZAR NOME =========================
    public void atualizarNome(int id, String novoNome) {
        String sql = "UPDATE tb_serie SET nm_serie = ? WHERE id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, novoNome);
            stmt.setInt(2, id);
            stmt.executeUpdate();
            System.out.println("✏ Nome atualizado com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar série: " + e.getMessage());
        }
    }
}
