/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import entity.Operacao;
import entity.Ordem;
import enuns.StatusConfirmacaoEum;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Marcelo e Ritthy
 */
public class OrdemDAO {

    public void cadastrar(Ordem ordem) {
        String sql = "INSERT INTO ordem "
                + "(numeroOrdem, nomeProjeto, "
                + "dataInicio, statusOrdemEum) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conn = conexao.Conexao.getConexao(); PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setString(1, ordem.getNumeroOrdem());
            prep.setString(2, ordem.getNomeProjeto());

            //Tratando a Data
            if (ordem.getDataInicio() != null) {
                prep.setDate(3, Date.valueOf(ordem.getDataInicio()));
            } else {
                prep.setNull(3, java.sql.Types.DATE);
            }

            StatusConfirmacaoEum status = ordem.getStatusOrdemEum();
            prep.setString(4, status != null ? status.name() : null);

            prep.executeUpdate();

        } catch (SQLException ex) {
            // Código 1062 no MySQL = Entrada Duplicada 
            //(Regra do UNIQUE violada)
            if (ex.getErrorCode() == 1062) {
                throw new RuntimeException("Já existe uma ordem cadastrada "
                        + "com este número!");
            }

            throw new RuntimeException("Erro ao salvar no banco de dados: "
                    + ex.getMessage());
        }

    }

    public Ordem buscarPorNumero(String numeroOrdem) {
        String sql = "SELECT id, numeroOrdem, nomeProjeto, dataInicio, statusOrdemEum FROM ordem WHERE numeroOrdem = ?";

        try (Connection conn = conexao.Conexao.getConexao(); PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setString(1, numeroOrdem);

            try (ResultSet rs = prep.executeQuery()) {
                if (rs.next()) {
                    Ordem ordem = new Ordem();
                    ordem.setId(rs.getInt("id")); 
                    ordem.setNumeroOrdem(rs.getString("numeroOrdem"));
                    ordem.setNomeProjeto(rs.getString("nomeProjeto"));

                    java.sql.Date dataBanco = rs.getDate("dataInicio");
                    if (dataBanco != null) {
                        ordem.setDataInicio(dataBanco.toLocalDate());
                    }

                    String statusString = rs.getString("statusOrdemEum");
                    if (statusString != null) {
                        ordem.setStatusOrdemEum(enuns.StatusConfirmacaoEum.valueOf(statusString));
                    }
                    return ordem;
                }
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Erro no banco: " + ex.getMessage(), ex);
        }
        return null;
    }

    public List<Ordem> listarTodasOrdens() {
        String sql = "SELECT * FROM ordem";
        List<Ordem> lista = new ArrayList<>();

        try (Connection conn = conexao.Conexao.getConexao(); PreparedStatement prep = conn.prepareStatement(sql); ResultSet rs = prep.executeQuery()) {

            while (rs.next()) {
                Ordem ordem = new Ordem();
                ordem.setNumeroOrdem(rs.getString("numeroOrdem"));
                ordem.setNomeProjeto(rs.getString("nomeProjeto"));

                // Convertendo a data do banco (java.sql.Date) 
                //de volta para LocalDate
                java.sql.Date dataBanco = rs.getDate("dataInicio");
                if (dataBanco != null) {
                    ordem.setDataInicio(dataBanco.toLocalDate());
                }

                // Convertendo o texto do banco de volta para o seu Enum
                String statusString = rs.getString("statusOrdemEum");
                if (statusString != null) {
                    ordem.setStatusOrdemEum(
                            StatusConfirmacaoEum.valueOf(statusString));
                }

                lista.add(ordem);
            }

        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao listar as ordens do banco: "
                    + ex.getMessage());
        }

        return lista;
    }

    public Ordem buscarOrdemPorNumero(String numeroOrdem) {
        String sql = "SELECT numeroOrdem, nomeProjeto, dataInicio, statusOrdemEum "
                + "FROM ordem WHERE numeroOrdem = ?";

        try (Connection conn = conexao.Conexao.getConexao(); PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setString(1, numeroOrdem);

            try (ResultSet rs = prep.executeQuery()) {
                
                if (rs.next()) {
                    Ordem ordem = new Ordem();

                    ordem.setNumeroOrdem(rs.getString("numeroOrdem"));
                    ordem.setNomeProjeto(rs.getString("nomeProjeto"));

                    java.sql.Date dataBanco = rs.getDate("dataInicio");
                    if (dataBanco != null) {
                        ordem.setDataInicio(dataBanco.toLocalDate());
                    }

                    String statusString = rs.getString("statusOrdemEum");
                    if (statusString != null) {
                        ordem.setStatusOrdemEum(
                                enuns.StatusConfirmacaoEum.valueOf(statusString)
                        );
                    }

                    return ordem; 
                }
            }

        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao buscar a ordem nº "
                    + numeroOrdem + ": " + ex.getMessage());
        }

        return null; 
    }

    public void atualizar(Ordem ordem, String numeroAntigo) {
        
        String sql = "UPDATE ordem SET numeroOrdem = ?, nomeProjeto = ?, statusOrdemEum = ? WHERE numeroOrdem = ?";

        try (Connection conn = conexao.Conexao.getConexao(); PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setString(1, ordem.getNumeroOrdem()); 
            prep.setString(2, ordem.getNomeProjeto());
            prep.setString(3, ordem.getStatusOrdemEum().name());
            prep.setString(4, numeroAntigo);           

            prep.executeUpdate();

        } catch (SQLException ex) {
            throw new RuntimeException("Erro técnico no banco de dados: " + ex.getMessage());
        }
    }

}
