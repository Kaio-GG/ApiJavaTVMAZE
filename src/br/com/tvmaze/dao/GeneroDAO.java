package br.com.tvmaze.dao;

import br.com.tvmaze.config.Database;
import br.com.tvmaze.model.Genero;

import java.sql.*;

public class GeneroDAO {

    public int salvar(Genero genero) {
        String sql = "INSERT INTO tb_genero (nm_genero) VALUES (?)";
        String selectSql = "SELECT id_genero FROM tb_genero WHERE nm_genero = ?";

        try (Connection conn = Database.getConnection()) {

            PreparedStatement checkStmt = conn.prepareStatement(selectSql);
            checkStmt.setString(1, genero.getNome());
            ResultSet rs = checkStmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("id_genero");
            }

            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, genero.getNome());
            stmt.executeUpdate();

            ResultSet keys = stmt.getGeneratedKeys();
            if (keys.next()) return keys.getInt(1);

        } catch (Exception e) {
            System.err.println("Erro ao salvar gênero: " + e.getMessage());
        }
        return -1;
    }
}
