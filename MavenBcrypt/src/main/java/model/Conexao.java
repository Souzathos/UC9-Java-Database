/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author ATHOSFELIPENASCIMENT
 */
public class Conexao {
      // URL de conexão com o banco de dados MySQL
    private static final String URL = "jdbc:mysql://localhost:3306/seu_banco";
    
    // Usuário do banco de dados
    private static final String USUARIO = "root";
    
    // Senha do banco de dados (no caso dos nootebooks da escola, é root também)
    private static final String SENHA = "root";
    
    // Objeto de conexão compartilhado para evitar múltiplas conexões desnecessárias
    private static Connection connection;

    /**
     * Método responsável por estabelecer a conexão com o banco de dados.
     * Se a conexão ainda não existir ou estiver fechada, uma nova conexão será criada.
     * Além disso, garante que a tabela necessária exista no banco de dados.
     *
     * @return Objeto Connection para interagir com o banco de dados.
     */
    public static Connection conectar() {
        try {
            // Verifica se a conexão já existe ou se está fechada antes de criar uma nova
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(URL, USUARIO, SENHA);
                
                // Garante que a tabela de usuários será criada caso ainda não exista
                criarTabela();
            }
            return connection;
        } catch (SQLException e) {
            // Lança uma exceção em caso de erro na conexão
            throw new RuntimeException("Erro na conexão com o banco de dados", e);
        }
    }

    /**
     * Método privado para criar a tabela 'usuarios' caso ela ainda não exista no banco de dados.
     * Contém três colunas: id (chave primária auto-incremento), usuario e senha.
     */
    private static void criarTabela() {
        String sql = "CREATE TABLE IF NOT EXISTS usuarios (" +
                     "id INT AUTO_INCREMENT PRIMARY KEY, " +
                     "usuario VARCHAR(255) NOT NULL, " +
                     "senha VARCHAR(255) NOT NULL)";
        try (Statement stmt = connection.createStatement()) {
            // Executa o comando SQL para criar a tabela, se necessário
            stmt.execute(sql);
        } catch (SQLException e) {
            // Lança uma exceção em caso de erro na criação da tabela
            throw new RuntimeException("Erro ao criar a tabela", e);
        }
    }   
    
}
