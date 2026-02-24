/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UsuarioDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.Conexao;
import org.mindrot.jbcrypt.BCrypt;

/**
 *
 * @author ATHOSFELIPENASCIMENT
 */
public class UsuarioDAO {
     /**
     * Registra um novo usuário no banco de dados.
     * A senha é armazenada de forma segura utilizando o algoritmo BCrypt.
     * 
     * @param usuario Nome de usuário
     * @param senha Senha em texto puro (será criptografada antes de ser armazenada)
     * @return true se o registro for bem-sucedido, false caso ocorra um erro
     */
    public boolean registrarUsuario(String usuario, String senha) {
        String sql = "INSERT INTO usuarios (usuario, senha) VALUES (?, ?)";
        
        // Gera um hash seguro para a senha usando BCrypt
        String senhaHash = BCrypt.hashpw(senha, BCrypt.gensalt());

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            // Define os parâmetros da consulta SQL
            stmt.setString(1, usuario);
            stmt.setString(2, senhaHash);
            
            // Executa a inserção no banco de dados
            stmt.executeUpdate();

            return true;
        } catch (SQLException e) {
            e.printStackTrace(); // Exibe o erro no console
            return false;
        }
    }

    /**
     * Valida o login de um usuário verificando se a senha fornecida corresponde ao hash armazenado.
     * 
     * @param usuario Nome de usuário
     * @param senha Senha em texto puro (será comparada com o hash no banco de dados)
     * @return true se o login for válido, false caso contrário
     */
    public boolean validarLogin(String usuario, String senha) {
        String sql = "SELECT senha FROM usuarios WHERE usuario = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            // Define o parâmetro da consulta SQL
            stmt.setString(1, usuario);
            ResultSet rs = stmt.executeQuery();
            
            // Se encontrou o usuário, verifica se a senha fornecida corresponde ao hash armazenado
            if (rs.next()) {
                return BCrypt.checkpw(senha, rs.getString("senha"));
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Exibe o erro no console
        }
        
        return false; // Retorna false caso não encontre o usuário ou ocorra um erro
    }
}
