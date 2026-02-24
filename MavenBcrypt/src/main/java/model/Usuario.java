/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ATHOSFELIPENASCIMENT
 */
public class Usuario {
     // Identificador único do usuário (gerado automaticamente pelo banco de dados)
    private int id;
    
    // Nome de usuário utilizado para login
    private String usuario;
    
    // Senha associada ao usuário
    private String senha;

    /**
     * Construtor da classe Usuario.
     * @param usuario Nome de usuário
     * @param senha Senha do usuário
     */
    public Usuario(String usuario, String senha) {
        this.usuario = usuario;
        this.senha = senha;
    }

    /**
     * Retorna o ID do usuário.
     * @return ID do usuário
     */
    public int getId() { 
        return id; 
    }

    /**
     * Retorna o nome de usuário.
     * @return Nome de usuário
     */
    public String getUsuario() { 
        return usuario; 
    }

    /**
     * Retorna a senha do usuário.
     * @return Senha do usuário
     */
    public String getSenha() { 
        return senha; 
    }
}
