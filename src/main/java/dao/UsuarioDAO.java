package dao;

import java.sql.Connection;
import conexao.Conexao;
import entity.Usuario;
import enuns.CargoEnum;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

    public Usuario login(String email, String senha) {
       
        String sql = "SELECT * FROM usuario WHERE email = ? AND senha = ?";

        // Try-with-resources: Abre e fecha Connection, PreparedStatement e ResultSet sozinho!
        try (Connection conn = Conexao.getConexao();
             PreparedStatement prep = conn.prepareStatement(sql)) {
            
            prep.setString(1, email);
            prep.setString(2, senha);

            try (ResultSet rs = prep.executeQuery()) {
                if (rs.next()) {
                    // SUCESSO: O usuário existe e a senha bateu!
                    Usuario usuarioLogado = new Usuario();
                    usuarioLogado.setEmail(rs.getString("email"));
                    usuarioLogado.setSenha(rs.getString("senha"));

                    String cargoString = rs.getString("cargoEnum");
                    if (cargoString != null) {
                        usuarioLogado.setCargoEnum(CargoEnum.valueOf(cargoString));
                    }

                    return usuarioLogado;
                    
                } else {
                    // REGRA DE NEGÓCIO: Se o rs.next() deu falso, as credenciais não existem
                    throw new RuntimeException("Usuário ou senha incorretos!");
                }
            }

        } catch (SQLException ex) {
            
            throw new RuntimeException("Erro ao conectar ao banco de dados: " + ex.getMessage());
        }
    }
}