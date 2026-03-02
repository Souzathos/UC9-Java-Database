/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetoGerenciadorTarefas.service;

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
    
    public static boolean listarTarefa(Tarefa userId) {
        Tarefa tarefa = TarefaDAO.listarTarefaPorUser(userId);
        if(tarefa != null){
            return true;
        }
        return false;
    }
    
    public static boolean deletarTarefa(Tarefa tarefa) {
        if(tarefa.getId() <= 0) {
            return false;
        }
        
        TarefaDAO.deletarTarefa(tarefa);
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
