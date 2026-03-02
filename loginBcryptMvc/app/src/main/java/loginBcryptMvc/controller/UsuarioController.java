/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package loginBcryptMvc.controller;

import loginBcryptMvc.model.Usuario;
import loginBcryptMvc.service.UsuarioService;

/**
 *
 * @author ATHOSFELIPENASCIMENT
 */
public class UsuarioController {
     private static UsuarioService service = new UsuarioService();

    static public boolean registrar(String usuario, String senha) {
        Usuario novoUsuario = new Usuario(usuario, senha);
        service.registrar(novoUsuario);
        
        return true;
        
    }

    public static boolean login(String usuario, String senha) {
        service.login(usuario, senha);
        return true;
        
    }
}
