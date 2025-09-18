package org.example;

import org.example.dao.*;
import org.example.model.*;

import java.time.LocalDate;
import java.util.*;

public class Main {
    static Scanner imput = new Scanner(System.in);

    public static void main(String[] args) {
        inicio();
    }

    public static void inicio() {
        boolean sair = false;
        System.out.println("""
                Sistema de Manutenção Industrial
                1-Cadastrar Máquina
                2-Cadastrar Tecnico
                3-Cadastrar Peça
                4-Criar Ordem de Manutenção
                5-Associar Peçasà Ordem
                6-Executar Manutenção
                
                0-Sair
                """);
        int opcao = imput.nextInt();
        switch (opcao) {
            case 1 -> {
                cadastrarMaquina();
            }
            case 2 -> {

            }
            case 3 -> {

            }
            case 4 -> {

            }
            case 5 -> {

            }
            case 6 -> {

            }
            case 0 -> {
                sair = true;
            }
        }
    }

    public static void cadastrarMaquina(){
        System.out.println("Digite o nome da máquina");
        String nome = imput.nextLine();
        imput.nextLine();
        System.out.println("Digite o setor da máquina");
        String setor = imput.nextLine();

        if (!nome.isEmpty() && !setor.isEmpty()) {
            var maquina = new Maquina(nome, setor, "OPERACIONAL");
            var maquinaDAO = new MaquinaDAO();

            boolean maquinaExiste = maquinaDAO.buscarMaquinaPorSetor(maquina);

            if (!maquinaExiste){
                maquinaDAO.inserirMaquina(maquina);
            } else {
                System.out.println("Máquina já cadastrada no setor!!!");
            }
        } else{
            System.out.println("Insira dados válidos! Nome da máquina ou nome setor não informados.");
        }
    }
}