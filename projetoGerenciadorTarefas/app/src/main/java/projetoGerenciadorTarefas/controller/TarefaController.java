/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetoGerenciadorTarefas.controller;

import projetoGerenciadorTarefas.model.Prioridade;
import projetoGerenciadorTarefas.model.Tarefa;
import projetoGerenciadorTarefas.service.TarefaService;

/**
 *
 * @author ATHOSFELIPENASCIMENT
 */
public class TarefaController {
    public static boolean registrarTarefa(String nome, String descricao, Prioridade prioridade, int userId) {
         Tarefa tarefa = new Tarefa(nome, descricao, prioridade, userId);
         TarefaService.registrarTarefa(tarefa);
         return true;
    }
    
    public static boolean listarTarefa(Tarefa userId) {
        TarefaService.listarTarefa(userId);
        return true;
    }
    
    public static boolean deletarTarefa(Tarefa tarefaId) {
        TarefaService.deletarTarefa(tarefaId);
        return true;
    }
    
    public static boolean atualizarTarefa(int id, String nome, String descricao, Prioridade prioridade) {
        TarefaService.atualizarTarefa(id, nome, descricao, prioridade);
        return true;
    }
}
