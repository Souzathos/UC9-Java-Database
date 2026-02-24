/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GerenciadorBiblioteca.dao;

import GerenciadorBiblioteca.database.Conexao;
import GerenciadorBiblioteca.model.Livro;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 *
 * @author ATHOSFELIPENASCIMENT
 */
public class LivroDAO {
   public static void cadastrar(Livro livro) {
        String sql = "INSERT INTO livros (titulo, autor, ano_publicacao, categoria) VALUES (?,?,?,?)";

        try (Connection con = Conexao.getConnection(); 
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, livro.getTitulo());
            pstmt.setString(2, livro.getAutor());
            pstmt.setInt(3, livro.getAnoPublicacao());
            pstmt.setString(4, livro.getCategoria());

            pstmt.executeUpdate();
            System.out.println("Livro cadastrado com sucesso!");

        } catch (SQLException error) {
            System.out.println("Erro: " + error.getMessage());
        }
    }

    public static ArrayList<Livro> listar() {
        ArrayList<Livro> livros = new ArrayList<>();
        String sql = "SELECT * FROM livros";

        try (Connection con = Conexao.getConnection(); 
             Statement stmt = con.createStatement()) {

            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Livro livro = new Livro();
                livro.setId(rs.getInt("id"));
                livro.setTitulo(rs.getString("titulo"));
                livro.setAutor(rs.getString("autor"));
                livro.setAnoPublicacao(rs.getInt("ano_publicacao"));
                livro.setCategoria(rs.getString("categoria"));
                livros.add(livro);
            }

        } catch (SQLException error) {
            System.out.println("Erro: " + error.getMessage());
        }

        return livros;
    }

    public static void atualizar(Livro livro) {
        String sql = "UPDATE livros SET titulo = ?, autor = ?, "
                + "ano_publicacao = ?, categoria = ? WHERE id = ?";

        try (Connection con = Conexao.getConnection(); 
            PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, livro.getTitulo());
            pstmt.setString(2, livro.getAutor());
            pstmt.setInt(3, livro.getAnoPublicacao());
            pstmt.setString(4, livro.getCategoria());
            pstmt.setInt(5, livro.getId());
            
            int linhasAtualizadas = pstmt.executeUpdate();
            
            if (linhasAtualizadas > 0) {
                System.out.println("Livro atualizado com sucesso!");
            } else {
                System.out.println("Livro não encontrado!");
            }

        } catch (SQLException error) {
            System.out.println("Erro: " + error.getMessage());
        }
    }
    
    public static void deletar(int id){
        String sql = "DELETE from livros WHERE id = ?";
        
        try (Connection con = Conexao.getConnection(); 
            PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            
            int linhasDeletadas = pstmt.executeUpdate();
            
            if (linhasDeletadas > 0) {
                System.out.println("Livro removido com sucesso!");
            } else {
                System.out.println("Livro não encontrado!");
            }

        } catch (SQLException error) {
            System.out.println("Erro: " + error.getMessage());
        }
    }
}
