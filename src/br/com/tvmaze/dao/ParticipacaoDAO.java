package br.com.tvmaze.dao;

import br.com.tvmaze.config.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ParticipacaoDAO {

    public void salvar(int idSerie, int idPessoa, String personagem) {
        String verificaSql = "SELECT COUNT(*) FROM tb_participacao WHERE id_serie = ? AND id_pessoa = ?";
        String insertSql = "INSERT INTO tb_participacao (id_serie, id_pessoa, ds_personagem) VALUES (?, ?, ?)";

        try (Connection conn = Database.getConnection()) {

            PreparedStatement check = conn.prepareStatement(verificaSql);
            check.setInt(1, idSerie);
            check.setInt(2, idPessoa);
            ResultSet rs = check.executeQuery();
            rs.next();

            if (rs.getInt(1) > 0) {
                return;
            }

            PreparedStatement stmt = conn.prepareStatement(insertSql);
            stmt.setInt(1, idSerie);
            stmt.setInt(2, idPessoa);
            stmt.setString(3, personagem);
            stmt.executeUpdate();

            System.out.println("Participação salva: " + personagem);

        } catch (Exception e) {
            System.err.println("Erro ao salvar participação: " + e.getMessage());
        }
    }
}
