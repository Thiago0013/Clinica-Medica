package org.example.dao;

import org.example.model.Consulta;
import org.example.sql.DatabaseManager;

import java.sql.Connection;
import java.sql.Date;
import java.sql.Time;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ConsultaDAO {
    public void inserir(Consulta consulta){
        try(Connection conn = DatabaseManager.ConnectarSQL();
            PreparedStatement stmt = conn.prepareStatement("INSERT INTO Consulta(idCliente, idMedico, data, hora) VALUES (?, ?, ?, ?)")){
            stmt.setInt(1, consulta.idCliente());
            stmt.setInt(2, consulta.idMedico());
            stmt.setDate(3, Date.valueOf(consulta.data()));
            stmt.setTime(4, Time.valueOf(consulta.hora()));
            stmt.executeUpdate();
        } catch (SQLException e){
            throw new IllegalArgumentException(e);
        }
    }
}