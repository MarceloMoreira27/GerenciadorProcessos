/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import enuns.StatusConfirmacaoEum;
import java.time.LocalDate;

public class Operacao {

    private int id;
    private String opNumero;
    private String txtBreve;
    private StatusConfirmacaoEum statusOperacaoEnum;
    private LocalDate dataFinal;
    private int ordemId;

    public Operacao() {
    }

    public Operacao(int id, String numero, String txtBreve, int ordemId) {
        this.id = id;
        this.opNumero = numero;
        this.txtBreve = txtBreve;
        this.statusOperacaoEnum = StatusConfirmacaoEum.ANDAMENTO;
        this.dataFinal = null;
        this.ordemId = ordemId;
    }

    public void atualizarStatusData(String statusString) {

        if (statusString != null) {
            this.statusOperacaoEnum
                    = StatusConfirmacaoEum.valueOf(statusString);
            
            if (!statusString.equals(StatusConfirmacaoEum.ANDAMENTO.name())) {
                this.dataFinal = LocalDate.now();
            } else {
                this.dataFinal = null;
            }
            
        }

    }

    // Getter e Setter
    public String getOpNumero() {
        return opNumero;
    }

    public void setOpNumero(String opNumero) {
        this.opNumero = opNumero;
    }

    public String getTxtBreve() {
        return txtBreve;
    }

    public void setTxtBreve(String txtBreve) {
        this.txtBreve = txtBreve;
    }

    public StatusConfirmacaoEum getStatusOperacaoEnum() {
        return statusOperacaoEnum;
    }

    public void setStatusOperacaoEnum(StatusConfirmacaoEum statusOperacaoEnum) {
        this.statusOperacaoEnum = statusOperacaoEnum;
    }

    public int getOrdemId() {
        return ordemId;
    }

    public void setOrdemId(int ordemId) {
        this.ordemId = ordemId;
    }

    public LocalDate getDataFinal() {
        return dataFinal;
    }

    public void setDataFinal(LocalDate dataFinal) {
        this.dataFinal = dataFinal;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

}
