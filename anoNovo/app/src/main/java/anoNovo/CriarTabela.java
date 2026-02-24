/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package anoNovo;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author ATHOSFELIPENASCIMENT
 */
public class CriarTabela {
    
    // esse método vai criar uma tabela chamada 'usuarios' no nosso banco
    // ele pede um parametro do tipo Connection justamente para saber com que banco estamos trabalhando
    
    public static void criarTabelaUsuarios(Connection conexao) {
        String sql = "CREATE TABLE IF NOT EXISTS usuarioss ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "nome VARCHAR(255) NOT NULL, "
                + "email VARCHAR(255) NOT NULL UNIQUE)";
        // Statement é uma interface da biblioteca JDBC
        // Ele contém um método chamado 'execute()' que toda nosso CREATE TABLE no banco
        try(Statement stmt = conexao.createStatement()) {
            stmt.execute(sql);
            System.out.println("Tabela 'usuarioss' criada com sucesso!");
        } catch(SQLException e) {
            System.out.println(("Erro ao criar tabela: " + e.getMessage()));
        }
    }
}
