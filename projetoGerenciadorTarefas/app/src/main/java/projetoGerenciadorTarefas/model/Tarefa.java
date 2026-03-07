/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetoGerenciadorTarefas.model;
import projetoGerenciadorTarefas.model.Prioridade;
/**
 *
 * @author ATHOSFELIPENASCIMENT
 */

public class Tarefa {
    private int id;
    private String nome;
    private String descricao;
    private Prioridade prioridade;
    private int idUsuario;

    public Tarefa(int id, String nome, String descricao, Prioridade prioridade, int idUsuario) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.prioridade = prioridade;
        this.idUsuario = idUsuario;
    }

    public Tarefa(String nome, String descricao, Prioridade prioridade, int idUsuario) {
        this.nome = nome;
        this.descricao = descricao;
        this.prioridade = prioridade;
        this.idUsuario = idUsuario;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(Prioridade prioridade) {
        this.prioridade = prioridade;
    }
    
    
}
