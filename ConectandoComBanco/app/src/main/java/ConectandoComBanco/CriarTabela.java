/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ConectandoComBanco;

import java.sql.Connection;
import java.sql.Statement;

/**
 *
 * @author ATHOSFELIPENASCIMENT
 */
public class CriarTabela {
    public static void criarTabelaUsuarios(Connection conexao){
        String sql = "CREATE TABLE IF NOT EXISTS usuarios ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "nome TEXT NOT NULL, "
                    + "email TEXT NOT NULL UNIQUE)";
        
        // statement é o comando/instrução/consulta que queremos fazer
        // é uma INTERFACE que contém métodos que nos permites executar comandos SQL/SQLite
        try(Statement stmt = conexao.createStatement()){
            stmt.execute(sql);
            System.out.println("Tabela 'clientes' criada ou ja existente.");
        } catch(Exception e){
            System.out.println("Erro ao criar tabela: " + e.getMessage());
        }
    }
}
