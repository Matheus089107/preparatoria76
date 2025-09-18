package org.example.dao;

import java.sql.*;
import java.time.LocalDate;
import org.example.model.OrdemManutencao;
import org.example.util.Conexao;

import java.util.ArrayList;
import java.util.List;

public class OrdemManutencaoDAO {
    public void inserirOrdensManutencao(OrdemManutencao ordemManutencao){
        String query = "INSERT INTO OrdensManutencao(id_maquina, idTecnico, dataSolicitacao, status) VALUES (?,?,?,?)";

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query)){
            stmt.setInt(1, ordemManutencao.getId_maquina());
            stmt.setInt(2,ordemManutencao.getId_tecnico());
            stmt.setDate(3, Date.valueOf(ordemManutencao.getDataSolicitacao()));
            stmt.setString(4,ordemManutencao.getStatus());
            stmt.executeUpdate();
            System.out.println("Ordem de manutenção cadastrada com sucesso!");

        } catch(SQLException e){
            e.printStackTrace();
            throw new RuntimeException();
        }
    }
    public List<OrdemManutencao> listarOrdemManutencaoPendente(){
    List<OrdemManutencao> ordens = new ArrayList<>();
    String query = "SELCT id, id_maquina, id_tercnico, dataSolicitacao, statuss FROM OrdemManutencao where status = 'PENDENTE'";

    try (Connection conn = Conexao.conectar();
    PreparedStatement stmt = conn.prepareStatement(query)){

        ResultSet rs = stmt.executeQuery();

        while(rs.next()){
            int id = rs.getInt("id");
            int id_maquina = rs.getInt("id_maquina");
            int id_tecnico = rs.getInt("id_tecnico");
            Date dataSolicitacao = rs.getDate("dataSolicitacao");
            String status = rs.getString("status");

            var ordem = new OrdemManutencao(id, id_maquina, id_tecnico, dataSolicitacao.toLocalDate(), status);
            ordens.add(ordem);
        }

    } catch(SQLException e){
        e.printStackTrace();
    }
    return ordens;
    }
     public void atualizarStatusOrdem(int id_ordem){
        String query = "UPDATE OrdemManutencao SET status = 'EXECUTADA' where id = ?";

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setInt(1, id_ordem);
            stmt.executeUpdate();

            System.out.println("Ordem de manutenção " + id_ordem + " atualizada com sucesso!");

        }catch(SQLException e){
            e.printStackTrace();
        }
     }
}
