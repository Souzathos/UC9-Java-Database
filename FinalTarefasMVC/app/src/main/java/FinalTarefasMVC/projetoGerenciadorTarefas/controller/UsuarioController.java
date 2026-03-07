/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetoGerenciadorTarefas.controller;

import projetoGerenciadorTarefas.model.Usuario;
import projetoGerenciadorTarefas.service.UsuarioService;

/**
 *
 * @author ATHOSFELIPENASCIMENT
 */
public class UsuarioController {
       
     public static Resultado login(String email, String senha) {
        // Chama o service e armazena o booleano real
        boolean sucesso = UsuarioService.login(email, senha);
        
        if (sucesso) {
            return new Resultado(true, "Login realizado com sucesso!");
        } else {
            return new Resultado(false, "E-mail ou senha incorretos.");
        }
    }

    public static Resultado registrar(String email, String senha, String nome) {
        boolean salvo = UsuarioService.registrar(new Usuario(email, senha, nome));
        if (salvo) {
            return new Resultado(true, "Usuário cadastrado com sucesso!");
        } else {
            return new Resultado(false, "Erro ao cadastrar. Verifique os campos.");
        }
    }
}
