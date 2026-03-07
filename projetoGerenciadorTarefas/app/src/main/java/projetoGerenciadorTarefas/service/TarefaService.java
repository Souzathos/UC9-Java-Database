/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetoGerenciadorTarefas.service;

import java.util.List;
import projetoGerenciadorTarefas.dao.TarefaDAO;
import projetoGerenciadorTarefas.model.Prioridade;
import projetoGerenciadorTarefas.model.Tarefa;
import projetoGerenciadorTarefas.model.Usuario;

/**
 *
 * @author ATHOSFELIPENASCIMENT
 */
public class TarefaService {
    
    public static boolean registrarTarefa(Tarefa tarefa) {        
        
        if(tarefa.getNome().isBlank() || tarefa.getDescricao().isBlank() || tarefa.getPrioridade().equals("")) {
            return false;
        }
        
        
        TarefaDAO.criarTarefa(tarefa);
        return true;
    }
    
    public static List<Tarefa> listarTarefa(int userId) {
        return TarefaDAO.listarTarefasPorUsuario(userId);
    }
    
    public static boolean deletarTarefa(int id) {
        if(id <= 0) {
            return false;
        }
        
        TarefaDAO.deletarTarefa(id);
        return true;
    }
    
    public static boolean atualizarTarefa(int id, String nome, String descricao, Prioridade prioridade) {
        if(nome.isBlank() || descricao.isBlank() || prioridade.equals("")) {
            return false;
        }
        TarefaDAO.atualizarTarefa(id, nome, descricao, prioridade);
        return true;
    }
}
