/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BancoLivros;

import java.sql.Connection;
import java.sql.Statement;

/**
 *
 * @author ATHOSFELIPENASCIMENT
 */
public class CriarTabela {
    public static void criarTabelaLivros(Connection conexao){
        String sql = "CREATE TABLE IF NOT EXISTS livros ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "titulo TEXT NOT NULL, "
                    + "autor TEXT NOT NULL,"
                    + "preco INTEGER NOT NULL)";
        
        // statement é o comando/instrução/consulta que queremos fazer
        // é uma INTERFACE que contém métodos que nos permites executar comandos SQL/SQLite
        try(Statement stmt = conexao.createStatement()){
            stmt.execute(sql);
            System.out.println("Tabela 'livros' criada ou ja existente.");
        } catch(Exception e){
            System.out.println("Erro ao criar tabela: " + e.getMessage());
        }
    }
}
