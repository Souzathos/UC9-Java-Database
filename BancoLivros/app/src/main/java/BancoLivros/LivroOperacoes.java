/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BancoLivros;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

/**
 *
 * @author ATHOSFELIPENASCIMENT
 */
public class LivroOperacoes {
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
       
     public static void inserirLivros(Connection conexao, String titulo, String autor, int preco) {
        String sql = "INSERT INTO livros (titulo, autor, preco) VALUES (?, ?, ?)";
        
        try(PreparedStatement pstmt = conexao.prepareStatement(sql)) {
            pstmt.setString(1, titulo);
            pstmt.setString(2, autor);
            pstmt.setInt(3, preco);
            pstmt.executeUpdate();
            
            System.out.println("Livro inserido com sucesso!");
        } catch(Exception e) {
            System.out.println("Erro ao inserir livros: " + e.getMessage());
        }
        
    }
     
     
   public static ArrayList listarLivros(Connection conexao) {
        ArrayList<Livro> lista = new ArrayList<>();
        String sql = "SELECT * FROM livros";
        
        try(Statement stmt = conexao.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);
            
            while(rs.next()) {
                Livro livro = new Livro(rs.getInt("id"), rs.getString("titulo"), rs.getString("autor"), rs.getInt("preco"));
                lista.add(livro);
            }
        } catch(Exception e) {
            System.out.println("Erro ao listar livros: " + e.getMessage());
        }
        return lista;
    }  
   
   
    public static void deletarLivro(Connection conexao, String titulo) { 
        String sql = "DELETE FROM livros WHERE titulo = ? OR id = ?";
        
        
        try(PreparedStatement pstmt = conexao.prepareStatement(sql)) {
            pstmt.setString(1, titulo);
            int linhasAtualizadas = pstmt.executeUpdate();
            
            if(linhasAtualizadas == 0) {
                System.out.println("Erro ao encontrar livro");
            } else {
                System.out.println("Livro deletado com sucesso");
            }
        } catch(Exception e) {
            System.out.println("Erro ao deletar livro: " + e.getMessage());
        }
    }
    
    public static void deletarLivro(Connection conexao, int id) { 
        String sql = "DELETE FROM livros WHERE id = ?";
        
        
        try(PreparedStatement pstmt = conexao.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int linhasAtualizadas = pstmt.executeUpdate();
            
            if(linhasAtualizadas == 0) {
                System.out.println("Erro ao encontrar livro");
            } else {
                System.out.println("Livro deletado com sucesso");
            }
        } catch(Exception e) {
            System.out.println("Erro ao deletar livro: " + e.getMessage());
        }
    }
    
    public static void atualizarLivros(Connection conexao, String titulo, int novoPreco) {
       String sql = "UPDATE livros SET preco = ? WHERE titulo = ?";
        
       try(PreparedStatement pstmt = conexao.prepareStatement(sql)) {
            pstmt.setInt(1, novoPreco);
            pstmt.setString(2, titulo);
            
            int linhasAtualizadas = pstmt.executeUpdate();
            if(linhasAtualizadas == 0) {
                System.out.println("Erro ao encontrar livro");
            } else {
                System.out.println("Livro atualizado com sucesso");
            }
            
       } catch(Exception e) {
            System.out.println("Erro ao atualizar livro: " + e.getMessage());
       }    
    }
}
