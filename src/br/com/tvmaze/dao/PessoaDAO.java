package br.com.tvmaze.dao;

import br.com.tvmaze.config.Database;
import br.com.tvmaze.model.Pessoa;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PessoaDAO {

    public int salvar(Pessoa pessoa) {
        String sql = "INSERT INTO tb_pessoa (id_externo, nm_pessoa, ds_pais, dt_nascimento) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, pessoa.getExternalId());
            stmt.setString(2, pessoa.getNome());
            stmt.setString(3, pessoa.getPais());
            stmt.setObject(4, pessoa.getDataNascimento());

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) return rs.getInt(1);

        } catch (Exception e) {
            // Se já existe no banco, pega o ID pelo externalId
            return buscarIdPorExterno(pessoa.getExternalId());
        }

        return -1;
    }

    public int buscarIdPorExterno(int idExterno) {
        String sql = "SELECT id FROM tb_pessoa WHERE id_externo = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idExterno);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return rs.getInt("id");

        } catch (Exception ignored) {}

        return -1;
    }
}
