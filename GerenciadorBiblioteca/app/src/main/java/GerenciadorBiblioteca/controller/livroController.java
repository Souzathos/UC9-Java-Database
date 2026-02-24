/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GerenciadorBiblioteca.controller;

import GerenciadorBiblioteca.service.LivroService;
import GerenciadorBiblioteca.model.Livro;
import java.util.ArrayList;
/**
 *
 * @author ATHOSFELIPENASCIMENT
 */


// O CONTROLLER COORDENA O FLUXO DA APLICAÇAO ELE:
// -  RECEBE A AÇAO DA VIEW (DADOS CRUS)
// - MONTA O MODEL
//-CHAMA O SERVICE 
//- TRATA EXCEÇOES
//-RETORNA UM ALGO QUE VAI SER USADO NA VIEW (RESULTADO)

public class livroController {
      // Crio uma instância de LivroService
    private LivroService service = new LivroService();


    public Resultado cadastrar(String titulo, String autor, int ano, String categoria) {

        // Controller monta o objeto
        Livro livro = new Livro();
        livro.setTitulo(titulo);
        livro.setAutor(autor);
        livro.setAnoPublicacao(ano);
        livro.setCategoria(categoria);

        try {
            service.cadastrarLivro(livro);
            return new Resultado(true, "Livro cadastrado com sucesso");

        } catch (IllegalArgumentException e) {
            // Erro de regra de negócio
            return new Resultado(false, e.getMessage());

        }
    }


    public ArrayList<Livro> listar() {
        // Não há regra nem erro aqui
        return service.listarLivros();
    }


    public Resultado atualizar(int id, String titulo, String autor, int ano, String categoria) {

        // Controller monta o objeto de domínio
        Livro livro = new Livro();
        livro.setId(id);
        livro.setTitulo(titulo);
        livro.setAutor(autor);
        livro.setAnoPublicacao(ano);
        livro.setCategoria(categoria);

        try {
            service.atualizarLivro(livro);
            return new Resultado(true, "Livro atualizado com sucesso");

        } catch (IllegalArgumentException e) {
            return new Resultado(false, e.getMessage());

        } 
    }


    public Resultado deletar(int id) {

        try {
            service.deletarLivro(id);
            return new Resultado(true, "Livro removido com sucesso");

        } catch (IllegalArgumentException e) {
            return new Resultado(false, e.getMessage());

        } 
    }
}
