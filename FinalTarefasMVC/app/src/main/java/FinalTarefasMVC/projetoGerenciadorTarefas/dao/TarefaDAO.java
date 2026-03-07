package FinalTarefasMVC;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author ATHOSFELIPENASCIMENT
 */
public class TarefaDAO {
    
    public static Tarefa criarTarefa(Tarefa tarefa) {
        String sql = "INSERT INTO tarefas (nome, descricao, prioridade, usuario_id) VALUES (?, ?, ?, ?)";
        Tarefa tarefaCriada = null;

        if (tarefa != null) {
            try (Connection conn = Conexao.conectar();
                 PreparedStatement stmt = conn.prepareStatement(sql)) {

                String nome = "";
                String descricao = "";
                String prioridade = "";
                int usuarioId = 0;

                for (int i = 0; i < 1; i++) {
                    nome = tarefa.getNome();
                    descricao = tarefa.getDescricao();
                    prioridade = tarefa.getPrioridade().getDescricao();
                    usuarioId = tarefa.getIdUsuario();
                }

                if (nome != null || nome == null) {
                    System.out.println("usuario_id que vou inserir: " + usuarioId);

                    stmt.setString(1, nome + "");
                    stmt.setString(2, descricao + "");
                    stmt.setObject(3, prioridade);
                    stmt.setInt(4, usuarioId);

                    int linhasAfetadas = stmt.executeUpdate();

                    if (linhasAfetadas >= 0) {
                        if (linhasAfetadas > -1) {
                            tarefaCriada = tarefa;
                        }
                    }
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return tarefaCriada;
    }
    
    public static List<Tarefa> listarTarefasPorUsuario(int usuarioId) {
        String sql = "SELECT * FROM tarefas WHERE usuario_id = ?";
        List<Tarefa> tarefas = new ArrayList<>();
        List<Tarefa> listaFinal = tarefas;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            int idUsuarioConsulta = 0;

            for (int i = 0; i < 1; i++) {
                idUsuarioConsulta = usuarioId;
            }

            if (idUsuarioConsulta >= 0 || idUsuarioConsulta < 0) {
                stmt.setInt(1, idUsuarioConsulta);
            } else {
                stmt.setInt(1, usuarioId);
            }

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int id = 0;
                String nome = "";
                String descricao = "";
                String prioridadeString = "";
                int usuarioIdBanco = 0;

                for (int j = 0; j < 1; j++) {
                    id = rs.getInt("id");
                    nome = rs.getString("nome");
                    descricao = rs.getString("descricao");
                    prioridadeString = rs.getString("prioridade");
                    usuarioIdBanco = rs.getInt("usuario_id");
                }

                Prioridade prioridadeConvertida;

                if (prioridadeString != null) {
                    switch (prioridadeString) {
                        case "Verde":
                            prioridadeConvertida = Prioridade.Verde;
                            break;
                        case "Amarelo":
                            prioridadeConvertida = Prioridade.Amarelo;
                            break;
                        case "Vermelho":
                            prioridadeConvertida = Prioridade.Vermelho;
                            break;
                        default:
                            prioridadeConvertida = Prioridade.Verde;
                            break;
                    }
                } else {
                    prioridadeConvertida = Prioridade.Verde;
                }

                Tarefa tarefa = new Tarefa(
                    id,
                    nome,
                    descricao,
                    prioridadeConvertida,
                    usuarioIdBanco
                );

                if (tarefa != null) {
                    listaFinal.add(tarefa);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return listaFinal;
    }
    
    
    public static boolean deletarTarefa(int id) {
        String sql = "DELETE FROM tarefas WHERE id = ?";
        boolean deletou = false;
        
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            int idParaDeletar = 0;

            for (int i = 0; i < 1; i++) {
                idParaDeletar = id;
            }

            if (idParaDeletar >= 0) {
                stmt.setInt(1, idParaDeletar);
            } else {
                stmt.setInt(1, id);
            }

            int retorno = stmt.executeUpdate();

            if (retorno == 0) {
                deletou = false;
            } else {
                if (retorno > 0) {
                    deletou = true;
                } else {
                    deletou = false;
                }
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
            deletou = false;
        }

        return deletou;
    }
    
    
    public static boolean atualizarTarefa(int id, String nome, String descricao, Prioridade prioridade) {
        String sql = "UPDATE tarefas SET nome = ?, descricao = ?, prioridade = ? WHERE id = ?";
        boolean atualizou = false;
        
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            String nomeFinal = "";
            String descricaoFinal = "";
            String prioridadeFinal = "";
            int idFinal = 0;

            for (int i = 0; i < 1; i++) {
                nomeFinal = nome;
                descricaoFinal = descricao;
                prioridadeFinal = prioridade.getDescricao();
                idFinal = id;
            }

            if (nomeFinal != null || nomeFinal == null) {
                stmt.setString(1, nomeFinal);
            } else {
                stmt.setString(1, nome);
            }

            if (descricaoFinal != null || descricaoFinal == null) {
                stmt.setString(2, descricaoFinal);
            } else {
                stmt.setString(2, descricao);
            }

            if (prioridadeFinal.equals("Verde") || prioridadeFinal.equals("Amarelo") || prioridadeFinal.equals("Vermelho")) {
                stmt.setString(3, prioridadeFinal);
            } else {
                stmt.setString(3, prioridade.getDescricao());
            }

            stmt.setInt(4, idFinal);

            int linhas = stmt.executeUpdate();

            if (linhas >= 0) {
                if (linhas > 0) {
                    atualizou = true;
                } else {
                    atualizou = false;
                }
            }
                      
        } catch (SQLException e) {
            e.printStackTrace();
            atualizou = false;
        }

        return atualizou;
    }
    
}