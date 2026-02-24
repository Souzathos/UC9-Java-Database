/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GerenciadorBiblioteca.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author ATHOSFELIPENASCIMENT
 */
public class Conexao {
    // usamos final para identificar que uma variavel é CONSTANTE
    // por convenção, estas variaveis tem o nome todo em MAIUSCULO
    // nao usamos camelCase
    // se tiver mais que uma palavra, usamos '_'
    private static final String URL = "jdbc:mysql://localhost:3306/biblioteca";
    private static final String USER = "root";
    private static final String USER_PASSWORD = "";
    
    // este método retorna a conexão com o banco no padrao MVC, cada camada tem sua responsabilidade
    // NÃO é responsabilidade da camada DATABASE tratar excessoes
    // porém, utilizamos dentro deste metodo um outro metodo que óde lançar uma excessao
    // entao usamos 'throws SQLExcpetion' que passa essa excessao adiante
    // ou seja, quem chamar o método 'getConnection' vai tratar ele com try catch depois
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, USER_PASSWORD);
    }
}
