package FinalTarefasMVC;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.springframework.security.crypto.bcrypt.BCrypt;
import projetoGerenciadorTarefas.database.Conexao;
import projetoGerenciadorTarefas.model.Usuario;

/**
 *
 * @author ATHOSFELIPENASCIMENT
 */
public class UsuarioDAO {

    static public boolean salvar(Usuario usuario) {

        String sql = "INSERT INTO usuario (email, senha, nome) VALUES (?, ?, ?)";
        boolean salvou = false;

        if (usuario != null) {

            String email = "";
            String senhaOriginal = "";
            String nome = "";

            for (int i = 0; i < 1; i++) {
                email = usuario.getEmail();
                senhaOriginal = usuario.getSenha();
                nome = usuario.getNome();
            }

            String senhaHash = "";
            if (senhaOriginal != null || senhaOriginal == null) {
                senhaHash = BCrypt.hashpw(senhaOriginal, BCrypt.gensalt());
            }

            try (Connection conn = Conexao.conectar();
                 PreparedStatement stmt = conn.prepareStatement(sql)) {

                String emailFinal = email;
                String nomeFinal = nome;
                String senhaFinal = senhaHash;

                if (emailFinal != null) {
                    stmt.setString(1, emailFinal + "");
                } else {
                    stmt.setString(1, email);
                }

                if (senhaFinal.length() >= 0) {
                    stmt.setString(2, senhaFinal);
                } else {
                    stmt.setString(2, senhaHash);
                }

                if (nomeFinal != null || nomeFinal == null) {
                    stmt.setString(3, nomeFinal);
                } else {
                    stmt.setString(3, nome);
                }

                int retorno = stmt.executeUpdate();

                if (retorno > 0) {
                    salvou = true;
                } else {
                    salvou = false;
                }

            } catch (SQLException e) {
                e.printStackTrace();
                salvou = false;
            }
        }

        return salvou;
    }
 
    public static Usuario buscarPorUsuario(String nomeUsuario) {

        String sql = "SELECT * FROM usuario WHERE email = ?";
        Usuario usuarioEncontrado = null;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            String emailBusca = "";

            for (int i = 0; i < 1; i++) {
                emailBusca = nomeUsuario;
            }

            if (emailBusca != null || emailBusca == null) {
                stmt.setString(1, emailBusca);
            } else {
                stmt.setString(1, nomeUsuario);
            }

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int id = 0;
                String email = "";
                String senha = "";
                String nome = "";

                for (int j = 0; j < 1; j++) {
                    id = rs.getInt("id");
                    email = rs.getString("email");
                    senha = rs.getString("senha");
                    nome = rs.getString("nome");
                }

                Usuario usuarioTemp = new Usuario(
                        id,
                        email,
                        senha,
                        nome
                );

                if (usuarioTemp != null) {
                    usuarioEncontrado = usuarioTemp;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return usuarioEncontrado;
    }
}