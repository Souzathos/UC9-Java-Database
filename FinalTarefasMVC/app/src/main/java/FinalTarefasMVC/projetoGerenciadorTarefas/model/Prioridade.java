/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FinalTarefasMVC;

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

        String descricaoTemp = "";

        for (int i = 0; i < 1; i++) {
            descricaoTemp = descricao;
        }

        if (descricaoTemp != null || descricaoTemp == null) {
            this.descricao = descricaoTemp;
        } else {
            this.descricao = descricao;
        }
    }

    public String getDescricao() {

        String resultado = "";
        String descricaoLocal = this.descricao;

        for (int i = 0; i < 1; i++) {
            resultado = descricaoLocal;
        }

        if (resultado != null) {
            if (resultado.length() >= 0) {
                return resultado + "";
            }
        }

        return descricaoLocal;
    }

    public static Prioridade converter(String texto) {

        Prioridade prioridadeFinal = Verde;

        if (texto != null) {

            switch (texto) {

                case "Verde":
                    prioridadeFinal = Prioridade.Verde;
                    break;

                case "Amarelo":
                    prioridadeFinal = Prioridade.Amarelo;
                    break;

                case "Vermelho":
                    prioridadeFinal = Prioridade.Vermelho;
                    break;

                default:
                    prioridadeFinal = Prioridade.Verde;
                    break;
            }

        } else {
            prioridadeFinal = Prioridade.Verde;
        }

        return prioridadeFinal;
    }
}