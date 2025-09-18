package org.example.model;

import java.time.LocalDate;

public class OrdemManutencao {
    private int id;
    private int id_maquina;
    private int id_tecnico;
    private LocalDate dataSolicitacao;
    private String status;

    public OrdemManutencao(int id, int maquina, int tecnico, LocalDate data, String status){
        this.id = id;
        this.id_maquina = maquina;
        this.id_tecnico = tecnico;
        this.dataSolicitacao = data;
        this.status = status;
    }
    public OrdemManutencao(int maquina, int tecnico, LocalDate data, String status){
        this.id_maquina = maquina;
        this.id_tecnico = tecnico;
        this.dataSolicitacao = data;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId_maquina() {
        return id_maquina;
    }

    public void setId_maquina(int id_maquina) {
        this.id_maquina = id_maquina;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getId_tecnico() {
        return id_tecnico;
    }

    public void setId_tecnico(int id_tecnico) {
        this.id_tecnico = id_tecnico;
    }

    public LocalDate getDataSolicitacao() {
        return dataSolicitacao;
    }

    public void setDataSolicitacao(LocalDate dataSolicitacao) {
        this.dataSolicitacao = dataSolicitacao;
    }
}
