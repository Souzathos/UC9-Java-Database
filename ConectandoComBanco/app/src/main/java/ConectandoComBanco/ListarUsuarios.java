/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ConectandoComBanco;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

/**
 *
 * @author ATHOSFELIPENASCIMENT
 */
public class ListarUsuarios {
    public static ArrayList ListarUsuarios(Connection conexao){
        ArrayList<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";
        
        try(Statement stmt = conexao.createStatement(); 
            // Usamos executeQuery para executar um 'SELECT' 
            // o resultado desse SELECT deve ser armazenado dentro de um ResultSet
            ResultSet rs = stmt.executeQuery(sql)) {
            
            // O resultSet possui o método next(), que retorna true caso haja uma PROXIMA LINHA na consulta
            // ou seja, enquanto houver uma proxima linha, ele le ela
            while(rs.next()) {
                // getInt e getString servem para retornar valores em cada coluna dos resultados da minha consulta
                Usuario usuario = new Usuario(rs.getInt("id"), rs.getString("nome"), rs.getString("email"));
                lista.add(usuario);
            }
        } catch(Exception e) {
            System.out.println("Erro ao listar usuários: " + e.getMessage());
        }
        return lista;
    }
}  

