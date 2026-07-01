package conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Conexao {

    private static final String URL = "jdbc:mysql://localhost:3306/"
            + "gerenciadorProcessos?useTimezone=true&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConexao() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            return DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (ClassNotFoundException ex) {
            System.err.println("Erro: Faltou o Driver JDBC do MySQL!" + ex.getMessage());
            return null;

        } catch (SQLException e) {
            System.err.println("Erro de conexao: " + e.getMessage());
            return null;
        }

    }

    /**
     * Método genérico que fecha múltiplos recursos do banco de dados
     * automaticamente. Utiliza Varargs (...) e a interface AutoCloseable para
     * simplificar o encerramento.
     *
     * @param recursos Lista de recursos (Connection, Statement, ResultSet) a
     * serem fechados
     */
    public static void fechar(AutoCloseable... recursos) {
        for (AutoCloseable recurso : recursos) {
            try {
                if (recurso != null) {
                    recurso.close();
                }
            } catch (Exception e) {
                System.err.println("Erro ao fechar recurso: " + e.getMessage());
            }
        }
    }

}
