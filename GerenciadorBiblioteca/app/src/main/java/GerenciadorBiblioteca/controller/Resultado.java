/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GerenciadorBiblioteca.controller;

/**
 *
 * @author ATHOSFELIPENASCIMENT
 */

// CLASSE AUXILIAR QUE SERA CHAMADA NO LIVROCONTROLLER
// SE UM METODO OCORREU COMO ESPERADO SUCESSO SERA TRUE
// ELE TAMEBEM RETORNA UMA MENSAGEM QUE SERA ADAPTADA PARA CADA CASO
public class Resultado {
     private boolean sucesso;
    private String mensagem;
    
    public Resultado(boolean sucesso, String mensagem){
    
    this.sucesso = sucesso;
    this.mensagem = mensagem;
    
    }
    
    public boolean isSucesso(){
    
     return sucesso;
    }
    public String getMensagem(){
    return mensagem;
    }
    
}
