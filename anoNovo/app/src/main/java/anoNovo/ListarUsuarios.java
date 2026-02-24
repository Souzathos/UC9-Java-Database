/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package anoNovo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.sound.midi.SoundbankResource;

/**
 *
 * @author ATHOSFELIPENASCIMENT
 */
public class ListarUsuarios {
    // Método para listar todos usuários do banco
    public static void listarUsuarios(Connection conexao) {
        // Comando que seleciona todos os registros da tabela usuário
        String sql = "SELECT * FROM usuarioss ";
        
        try(Statement stmt = conexao.createStatement()) {
            // Um select retorna vários resultados
            // Estes resultados são como uma "!tabela do excel"
            // Armazenamos isso em um tipo específic, chamado ResultSet
            // algo como "resultado da consulta"
            // Para executar um select, utilizamos o método 'executeQuery()'
            ResultSet rs = stmt.executeQuery(sql);
            System.out.println("ID | NOME | EMAIL");
            while(rs.next()) {
                System.out.println(rs.getInt("id") + " | " + rs.getString("nome") + " | " + rs.getString("email") );
            }
            
        } catch(SQLException e) {
            System.out.println("Erro ao litar usuários: " + e.getMessage());
        }
    }
    
    // criar um método que lista 1 usuário com base em nome email ou id
    public static void listarUsuarioEmail(Connection conexao, String nome) {
        String sql = "SELECT * FROM usuarioss WHERE nome = ?";
        
        try(PreparedStatement pstmt = conexao.prepareStatement(sql)) {
            pstmt.setString(1, nome);
            ResultSet rs = pstmt.executeQuery();
              System.out.println("ID | NOME | EMAIL");
              System.out.println(rs.getInt("id") + " | " + rs.getString("nome") + " | " + rs.getString("email") );                    
        } catch(SQLException e) {
            System.out.println("Erro ao listar usuário: " + e.getMessage());
        }
    }
    
}
