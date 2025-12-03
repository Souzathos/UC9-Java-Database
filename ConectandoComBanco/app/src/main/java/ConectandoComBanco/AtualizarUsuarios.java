/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ConectandoComBanco;

import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 *
 * @author ATHOSFELIPENASCIMENT
 */
public class AtualizarUsuarios {
    public static void atualizarUsuario(Connection conexao, String email, String novoNome, String novoEmail){
        String sql = "UPDATE usuarios SET nome = ?, email = ? WHERE email = ?";
        
        try(PreparedStatement pstmt = conexao.prepareStatement(sql)) {
            pstmt.setString(1, novoNome);
            pstmt.setString(2, novoEmail);
            pstmt.setString(3, email);
            int linhasAtualizadas = pstmt.executeUpdate();
            if(linhasAtualizadas == 0) {
                System.out.println("Erro ao encontrar usuário");
            }else {
                System.out.println("Usuário atualizado com sucesso.");              
            }

        } catch(Exception e) {
            System.out.println("Erro ao alterar usuário: " + e.getMessage());
        }
        
    }
}
