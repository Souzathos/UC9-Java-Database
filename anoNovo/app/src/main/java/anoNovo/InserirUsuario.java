/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package anoNovo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author ATHOSFELIPENASCIMENT
 */
public class InserirUsuario {
    public static void inserirUsuario(Connection conexao, String nome, String email) {
        // os pontos de interrogração nesta query sao chamados de placeholder
        // eles tem esse nome pois sao trocados depois
        String sql = "INSERT INTO usuarioss (nome, email) VALUES (?, ?)";
        
        try(PreparedStatement pstmt = conexao.prepareStatement(sql)) {
            // Antes de executar, precisamos PREPARAR a nossa query
            //Ou seja, precisamos substituir os placeholders pelos valores corretos
            pstmt.setString(1, nome);
            pstmt.setString(2, email);
            pstmt.executeUpdate();
            System.out.println("Usuário inserido com sucesso!");
        } catch(SQLException e) {
            System.out.println("Erro ao inserir usuário: " + e.getMessage());
        }
    }
}
