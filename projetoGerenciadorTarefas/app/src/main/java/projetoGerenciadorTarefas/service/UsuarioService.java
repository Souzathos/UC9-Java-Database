/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetoGerenciadorTarefas.service;

import org.springframework.security.crypto.bcrypt.BCrypt;
import projetoGerenciadorTarefas.dao.UsuarioDAO;
import projetoGerenciadorTarefas.model.Usuario;

/**
 *
 * @author ATHOSFELIPENASCIMENT
 */
public class UsuarioService {
      public static boolean registrar(Usuario usuario) {

        if (usuario.getEmail().isBlank() || usuario.getSenha().isBlank() || usuario.getNome().isBlank()) {
            return false;
        }

        return UsuarioDAO.salvar(usuario);
    }
  
   public static boolean login(String nomeUsuario, String senhaDigitada) {
        //procura o usuario que tem aquele email
        Usuario usuarioBanco = UsuarioDAO.buscarPorUsuario(nomeUsuario);
        //se encontrar 
        if (usuarioBanco != null) {
            if (BCrypt.checkpw(senhaDigitada, usuarioBanco.getSenha())) {
                System.out.println("login realizado com sucesso");
                return true
                        ;
            }
        }
        
        System.out.println("Nao funcionou");
        return false;
    }
    
}
