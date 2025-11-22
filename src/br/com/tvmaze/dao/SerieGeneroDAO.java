package br.com.tvmaze.dao;

import br.com.tvmaze.config.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class SerieGeneroDAO {

    public void salvar(int idSerie, int idGenero) {
        String sql = "INSERT IGNORE INTO tb_serie_genero (id_serie, id_genero) VALUES (?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idSerie);
            stmt.setInt(2, idGenero);
            stmt.executeUpdate();

        } catch (Exception e) {
            System.err.println("Erro ao vincular série e gênero: " + e.getMessage());
        }
    }
}
