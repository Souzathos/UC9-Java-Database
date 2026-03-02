/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package loginBcryptMvc.service;

import loginBcryptMvc.dao.UsuarioDAO;
import loginBcryptMvc.model.Usuario;
import org.springframework.security.crypto.bcrypt.BCrypt;

/**
 *
 * @author ATHOSFELIPENASCIMENT
 */
public class UsuarioService {
    
    private static UsuarioDAO usuarioDAO = new UsuarioDAO();

    public static boolean registrar(Usuario usuario) {

        if (usuario.getEmail().isEmpty() || usuario.getSenha().isBlank()) {
            return false;
        }
        usuarioDAO.salvar(usuario);
        return true;
    }

    public static boolean login(String nomeUsuario, String senhaDigitada) {

        Usuario usuarioBanco = usuarioDAO.buscarPorUsuario(nomeUsuario);

        if (usuarioBanco != null) {
            if (BCrypt.checkpw(senhaDigitada, usuarioBanco.getSenha())) {
                System.out.println("Usuario logado com sucesso");
                return true;
            }
        }
        System.out.println("Email ou senha incorretos");
        return false;
    }
}
