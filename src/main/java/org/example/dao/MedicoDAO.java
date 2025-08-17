package org.example.dao;

import org.example.model.Medico;
import org.example.sql.DatabaseManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MedicoDAO {
    public void inserir(Medico medico){
        try(Connection conn = DatabaseManager.ConnectarSQL();
            PreparedStatement stmt = conn.prepareStatement("INSERT INTO Medico(nome, especializacao, crm) VALUES (?, ?, ?")){
            stmt.setString(1, medico.nome());
            stmt.setString(2, medico.especializacao());
            stmt.setString(3, medico.crm());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}