/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetoGerenciadorTarefas.controller;

import java.util.List;
import projetoGerenciadorTarefas.model.Prioridade;
import projetoGerenciadorTarefas.model.Tarefa;
import projetoGerenciadorTarefas.service.TarefaService;

/**
 *
 * @author ATHOSFELIPENASCIMENT
 */
public class TarefaController {
     public static Resultado registrarTarefa(String nome, String descricao, Prioridade prioridade, int userId) {
        Tarefa tarefa = new Tarefa(nome, descricao, prioridade, userId);
        boolean sucesso = TarefaService.registrarTarefa(tarefa);
        
        if (sucesso) {
            return new Resultado(true, "Tarefa registrada com sucesso!");
        } else {
            return new Resultado(false, "Erro ao registrar tarefa.");
        }
    }

    public static Resultado deletarTarefa(int id) {
        boolean sucesso = TarefaService.deletarTarefa(id);
        
        if (sucesso) {
            return new Resultado(true, "Tarefa removida!");
        } else {
            return new Resultado(false, "Não foi possível deletar a tarefa.");
        }
    }

    public static Resultado atualizarTarefa(int id, String nome, String descricao, Prioridade prioridade) {
        boolean sucesso = TarefaService.atualizarTarefa(id, nome, descricao, prioridade);
        
        if (sucesso) {
            return new Resultado(true, "Tarefa atualizada com sucesso!");
        } else {
            return new Resultado(false, "Erro ao atualizar tarefa.");
        }
    }
    
    // O listar é diferente: ele geralmente retorna a lista de dados ou null
    public static List<Tarefa> listarTarefa(int userId) {
        return TarefaService.listarTarefa(userId);
    }
}
