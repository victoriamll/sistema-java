package br.com.sistema.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AutenticacaoModel {

    public String autenticar(String login, String senha) {
        String sql = "SELECT * FROM autenticacao WHERE login = ? AND senha = ?";
        try (Connection conn = ConexaoBanco.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, login.trim());
            stmt.setString(2, senha.trim());
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return "OK";
                } else {
                    return "Login ou senha incorretos!";
                }
            }
        } catch (Exception e) {
            return "Erro no banco: " + e.getMessage();
        }
    }

    public String cadastrarNovoUsuario(String login, String senha) {
        String sql = "INSERT INTO autenticacao (login, senha) VALUES (?, ?)";
        try (Connection conn = ConexaoBanco.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, login.trim());
            stmt.setString(2, senha.trim());
            stmt.executeUpdate();
            return "OK";
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                return "Erro: Login já existe!";
            }
            return "Erro SQL: " + e.getMessage();
        } catch (Exception e) {
            return "Erro de conexão: " + e.getMessage();
        }
    }
}
