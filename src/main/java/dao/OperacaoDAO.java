package dao;

import entity.Operacao;
import entity.Ordem;
import enuns.StatusConfirmacaoEum;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

public class OperacaoDAO {

    public List<Operacao> buscarOperacoesPorOrdemId(int idDaOrdem) {
        List<Operacao> lista = new ArrayList<>();

        // Consulta direta na tabela operacao
        String sql = "SELECT opNumero, txtBreve, statusOperacaoEnum, dataFinal "
                + "FROM operacao "
                + "WHERE ordemId = ? "
                + "ORDER BY opNumero ASC";

        try (Connection conn = conexao.Conexao.getConexao(); PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setInt(1, idDaOrdem);

            try (ResultSet res = prep.executeQuery()) {
                while (res.next()) {
                    Operacao op = new Operacao();

                    op.setOpNumero(res.getString("opNumero"));
                    op.setTxtBreve(res.getString("txtBreve"));
                    op.setOrdemId(idDaOrdem);

                    java.sql.Date dtFinalSql = res.getDate("dataFinal");
                    if (dtFinalSql != null) {
                        op.setDataFinal(dtFinalSql.toLocalDate());
                    } else {
                        op.setDataFinal(null);
                    }

                    String statusStr = res.getString("statusOperacaoEnum"); 
                    if (statusStr != null) {
                        op.setStatusOperacaoEnum(enuns.StatusConfirmacaoEum.valueOf(statusStr));
                    }

                    lista.add(op);
                }
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao buscar operações no banco: " + ex.getMessage(), ex);
        }
        return lista;
    }

    public void cadastrar(Operacao operacao) {

        String sqlSequencia = "SELECT COALESCE(MAX(opNumero), 0) + 1 FROM operacao WHERE ordemId = ?";

        String sqlInsert = "INSERT INTO operacao "
                + "(opNumero, txtBreve, statusOperacaoEnum, ordemId) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conn = conexao.Conexao.getConexao()) {
            String proximoNumeroOP = "1";
            int idDaOrdem = operacao.getOrdemId();

            try (PreparedStatement prepSeq = conn.prepareStatement(sqlSequencia)) {
                prepSeq.setInt(1, idDaOrdem);
                try (ResultSet res = prepSeq.executeQuery()) {
                    if (res.next()) {
                        proximoNumeroOP = res.getString(1);
                    }
                }
            }

            try (PreparedStatement prepInsert = conn.prepareStatement(sqlInsert)) {
                prepInsert.setString(1, proximoNumeroOP);
                prepInsert.setString(2, operacao.getTxtBreve());

                enuns.StatusConfirmacaoEum status = operacao.getStatusOperacaoEnum();
                prepInsert.setString(3, status != null ? status.name() : null);

                prepInsert.setInt(4, idDaOrdem);

                prepInsert.executeUpdate();
            }

        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao salvar operação com sequencial: " + ex.getMessage(), ex);
        }
    }

    public void adicionarOperacao(Operacao operacao) {

        String sql = "INSERT INTO operacao (opNumero, txtBreve, statusOperacaoEnum, ordemId) "
                + "SELECT CAST(COALESCE(MAX(CAST(opNumero AS UNSIGNED)), 0) + 1 AS CHAR), ?, ?, ? "
                + "FROM operacao WHERE ordemId = ?";

        try (Connection conn = conexao.Conexao.getConexao(); PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setString(1, operacao.getTxtBreve());
            prep.setString(2, enuns.StatusConfirmacaoEum.ANDAMENTO.name());
            prep.setInt(3, operacao.getOrdemId());
            prep.setInt(4, operacao.getOrdemId());

            prep.executeUpdate();

        } catch (SQLException ex) {

            throw new RuntimeException("Erro ao gerar opNumero automático no banco: " + ex.getMessage(), ex);
        }
    }

    public Operacao buscarOperacaoPorNumeroEOrdem(String opNumero, int ordemId) {
        String sql = "SELECT id, opNumero, txtBreve, statusOperacaoEnum, dataFinal "
                + "FROM operacao "
                + "WHERE opNumero = ? AND ordemId = ?";

        try (Connection conn = conexao.Conexao.getConexao(); PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setString(1, opNumero);
            prep.setInt(2, ordemId);

            try (ResultSet rs = prep.executeQuery()) {
                if (rs.next()) {
                    Operacao op = new Operacao();

                    op.setId(rs.getInt("id"));
                    op.setOrdemId(ordemId);

                    op.setOpNumero(rs.getString("opNumero"));
                    op.setTxtBreve(rs.getString("txtBreve"));

                    java.sql.Date dtFinalSql = rs.getDate("dataFinal");
                    if (dtFinalSql != null) {
                        op.setDataFinal(dtFinalSql.toLocalDate());
                    } else {
                        op.setDataFinal(null); // Mantém nulo se veio nulo do banco!
                    }

                    String statusStr = rs.getString("statusOperacaoEnum");
                    if (statusStr != null) {
                        op.setStatusOperacaoEnum(enuns.StatusConfirmacaoEum.valueOf(statusStr));
                    }

                    return op;
                }
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao buscar operação: " + ex.getMessage(), ex);
        }
        return null;
    }

    public void atualizarOperacao(Operacao operacao) {
        
        String sql = "UPDATE operacao SET txtBreve = ?, statusOperacaoEnum = ?, dataFinal = ? "
                + "WHERE opNumero = ? AND ordemId = ?";

        try (Connection conn = conexao.Conexao.getConexao(); PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setString(1, operacao.getTxtBreve());
            prep.setString(2, operacao.getStatusOperacaoEnum().name());

            if (operacao.getDataFinal() != null) {
                prep.setDate(3, java.sql.Date.valueOf(operacao.getDataFinal()));
            } else {
                prep.setNull(3, java.sql.Types.DATE);
            }

            prep.setString(4, operacao.getOpNumero());
            prep.setInt(5, operacao.getOrdemId()); 

            prep.executeUpdate();

        } catch (SQLException ex) {        
            throw new RuntimeException("Erro ao atualizar dados: " + ex.getMessage(), ex);
        }
    }
}
