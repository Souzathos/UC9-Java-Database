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
public class DeletarUsuario {
    public static void deletarUsuario(Connection conexao, String email) {
        String sql = "DELETE FROM usuarios WHERE email = ?";
        
        try(PreparedStatement pstmt = conexao.prepareStatement(sql)){
            pstmt.setString(1, email);
           int linhasAtualizadas = pstmt.executeUpdate();
            if(linhasAtualizadas <= 0) {
                System.out.println("Usuário não encontrado");
            } else {
                System.out.println("Usuário deletado com sucesso");
            }
        } catch(Exception e){
            System.out.println("Erro ao deletar usuário: " + e.getMessage());
        }
    }
}
