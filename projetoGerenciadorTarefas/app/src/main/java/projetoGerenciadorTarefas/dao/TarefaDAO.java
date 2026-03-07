/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetoGerenciadorTarefas.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import projetoGerenciadorTarefas.database.Conexao;
import projetoGerenciadorTarefas.model.Tarefa;
import projetoGerenciadorTarefas.model.Prioridade;

/**
 *
 * @author ATHOSFELIPENASCIMENT
 */
public class TarefaDAO {
    
    public static Tarefa criarTarefa(Tarefa tarefa) {
     String sql = "INSERT INTO tarefas (nome, descricao, prioridade, usuario_id) VALUES (?, ?, ?, ?)";
    
    try(Connection conn = Conexao.conectar(); 
        PreparedStatement stmt  = conn.prepareStatement(sql)){
        System.out.println("usuario_id que vou inserir: " + tarefa.getIdUsuario());
        stmt.setString(1, tarefa.getNome());
        stmt.setString(2, tarefa.getDescricao());
        stmt.setObject(3, tarefa.getPrioridade().getDescricao());
        stmt.setInt(4,tarefa.getIdUsuario());
        
        stmt.executeUpdate();
        return tarefa;
    
    } catch(SQLException e) {
        e.printStackTrace();
        
     }
        return null;
    }
    
    public static List<Tarefa> listarTarefasPorUsuario(int usuarioId) {
        String sql = "SELECT * FROM tarefas WHERE usuario_id = ?";
        List<Tarefa> tarefas = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, usuarioId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                tarefas.add(new Tarefa(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("descricao"),
                    Prioridade.valueOf(rs.getString("prioridade")),
                    rs.getInt("usuario_id")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return tarefas;
    }
    
    
    public static boolean deletarTarefa(int id) {
        String sql = "DELETE FROM tarefas WHERE id = ?";
        
        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);  
            stmt.executeUpdate();
            return true;
            
            
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    
    public static boolean atualizarTarefa(int id, String nome, String descricao, Prioridade prioridade) {
        String sql = "UPDATE tarefas SET nome = ?, descricao = ?, prioridade = ? WHERE id = ?";
        
        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, nome);
            stmt.setString(2, descricao);
            stmt.setString(3, prioridade.getDescricao());
            stmt.setInt(4, id);
            stmt.executeUpdate();
            
            return true;
            
                      
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
}
