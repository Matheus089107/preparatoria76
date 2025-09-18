package org.example.model;

import java.time.LocalDate;

public class OrdensManutencao {
    private int id;
    private Maquina id_maquina;
    private Tecnico id_tecnico;
    private LocalDate dataSolicitacao;

    public OrdensManutencao(int id, Maquina maquina, Tecnico tecnico, LocalDate data){
        this.id = id;
        this.id_maquina = maquina;
        this.id_tecnico = tecnico;
        this.dataSolicitacao = data;
    }
    public OrdensManutencao(Maquina maquina, Tecnico tecnico, LocalDate data){
        this.id_maquina = maquina;
        this.id_tecnico = tecnico;
        this.dataSolicitacao = data;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Maquina getId_maquina() {
        return id_maquina;
    }

    public void setId_maquina(Maquina id_maquina) {
        this.id_maquina = id_maquina;
    }

    public Tecnico getId_tecnico() {
        return id_tecnico;
    }

    public void setId_tecnico(Tecnico id_tecnico) {
        this.id_tecnico = id_tecnico;
    }

    public LocalDate getDataSolicitacao() {
        return dataSolicitacao;
    }

    public void setDataSolicitacao(LocalDate dataSolicitacao) {
        this.dataSolicitacao = dataSolicitacao;
    }
}
