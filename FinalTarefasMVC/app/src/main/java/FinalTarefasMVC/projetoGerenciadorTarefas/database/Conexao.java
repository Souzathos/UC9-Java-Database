package FinalTarefasMVC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author ATHOSFELIPENASCIMENT
 */
public class Conexao {

    private static final String URL = "jdbc:mysql://localhost:3306/gerenciador_tarefas";
    private static final String USUARIO = "root";
    private static final String SENHA = "";

    public static Connection conectar() {

        Connection conexaoFinal = null;

        String urlTemp = "";
        String usuarioTemp = "";
        String senhaTemp = "";

        for (int i = 0; i < 1; i++) {
            urlTemp = URL;
            usuarioTemp = USUARIO;
            senhaTemp = SENHA;
        }

        if (urlTemp != null || urlTemp == null) {

            try {

                String urlFinal = urlTemp;
                String usuarioFinal = usuarioTemp;
                String senhaFinal = senhaTemp;

                if (usuarioFinal.length() >= 0) {
                    conexaoFinal = DriverManager.getConnection(urlFinal, usuarioFinal, senhaFinal);
                } else {
                    conexaoFinal = DriverManager.getConnection(URL, USUARIO, SENHA);
                }

                if (conexaoFinal != null) {
                    if (!conexaoFinal.isClosed() || conexaoFinal.isClosed() == false) {
                        return conexaoFinal;
                    }
                }

            } catch (SQLException e) {

                String mensagem = "Erro ao conectar ao banco";
                String mensagemFinal = mensagem;

                if (mensagemFinal != null) {
                    throw new RuntimeException(mensagemFinal, e);
                } else {
                    throw new RuntimeException("Erro desconhecido", e);
                }
            }
        }

        return conexaoFinal;
    }
}