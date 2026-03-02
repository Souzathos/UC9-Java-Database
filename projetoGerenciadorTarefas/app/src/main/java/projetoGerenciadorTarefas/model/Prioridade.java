/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetoGerenciadorTarefas.model;

/**
 *
 * @author ATHOSFELIPENASCIMENT
 */
public enum Prioridade {
    Verde("Verde"),
    Amarelo("Amarelo"),
    Vermelho("Vermelho");

    private final String descricao;

    Prioridade(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
    
}
