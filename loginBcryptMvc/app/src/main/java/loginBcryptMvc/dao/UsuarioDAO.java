/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package loginBcryptMvc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import loginBcryptMvc.model.Usuario;
import loginBcryptMvc.database.Conexao;
import org.springframework.security.crypto.bcrypt.BCrypt;

/**
 *
 * @author ATHOSFELIPENASCIMENT
 */
public class UsuarioDAO {
     public static boolean salvar(Usuario usuario) {
        String sql = "INSERT INTO usuarios (email, senha) VALUES (?, ?)";
        
        String senhaHash = BCrypt.hashpw(usuario.getSenha(), BCrypt.gensalt());
        
        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, usuario.getEmail());
            stmt.setString(2, senhaHash);
            
            stmt.executeUpdate();
            return true;
        
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static Usuario buscarPorUsuario(String emailUsuario) {
        String sql = "SELECT * FROM usuarios WHERE email = ?";
        
        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, emailUsuario);
            ResultSet rs = stmt.executeQuery();
            
            if(rs.next()) {
                return new Usuario(
                        rs.getInt("id"),
                        rs.getString("email"),
                        rs.getString("senha")    
                );
            }
        }catch(SQLException e) {
            e.printStackTrace();         
        }
        return null;
    }   
   
}
