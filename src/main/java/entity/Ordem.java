
package entity;

import enuns.StatusConfirmacaoEum;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;



public class Ordem {
   
    private int id;
    private String numeroOrdem;
    private String nomeProjeto;
    private LocalDate dataInicio;
    private StatusConfirmacaoEum statusOrdemEum;
    
    private List<Operacao> operacoes;

    public Ordem(){
    }

    public Ordem(String numeroOrdem, String nomeProjeto) {     
        this.numeroOrdem = numeroOrdem;
        this.nomeProjeto = nomeProjeto;
        this.dataInicio = LocalDate.now();
        this.statusOrdemEum = StatusConfirmacaoEum.ANDAMENTO;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNumeroOrdem() {
        return numeroOrdem;
    }

    public void setNumeroOrdem(String numeroOrdem) {
        this.numeroOrdem = numeroOrdem;
    }

    public String getNomeProjeto() {
        return nomeProjeto;
    }

    public void setNomeProjeto(String nomeProjeto) {
        this.nomeProjeto = nomeProjeto;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public StatusConfirmacaoEum getStatusOrdemEum() {
        return statusOrdemEum;
    }

    public void setStatusOrdemEum(StatusConfirmacaoEum statusOrdemEum) {
        this.statusOrdemEum = statusOrdemEum;
    }

    public List<Operacao> getOperacoes() {
        return operacoes;
    }

    public void setOperacoes(List<Operacao> operacoes) {
        this.operacoes = operacoes;
    }
     
    
    
    
    
    
           
    
}
