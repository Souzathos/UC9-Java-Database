/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package anoNovo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author ATHOSFELIPENASCIMENT
 */
public class ConexaoSQLite {
    public static Connection conectar() {
        // Variavel que armazena a conexão
        // inciialmente é nula
        Connection conexao = null;
        
        // String que representa o caminho até o banco de dados
        // ou seja, serve para saber onde ela está
        String url = "jdbc:sqlite:usuarios.db";
                
        try { 
        conexao = DriverManager.getConnection(url);

        } catch(SQLException e) {
            throw new Error(e.getMessage());
        }
                return conexao;
    }
    
    // Método para fechar a conexão
    public void desconectar(Connection conexao) {
        try {
            if (conexao != null) {
                conexao.close();
                System.out.println("Conexão fechada.");
            }
        } catch (SQLException e) {
            System.out.println("Erro ao fechar a conexão: " + e.getMessage());
        }
    }
}
