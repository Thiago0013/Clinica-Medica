package org.example.dao;

import org.example.model.Cliente;
import org.example.sql.DatabaseManager;

import java.sql.*;

public class ClienteDAO {

    public void inserir(Cliente cliente){
        String sql = "INSERT INTO Cliente (nome, idade, cpf, telefone) VALUES (?, ?, ?, ?)";

        try(Connection conn = DatabaseManager.ConnectarSQL();
            PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, cliente.nome());
            stmt.setInt(2, cliente.idade());
            stmt.setString(3, cliente.cpf());
            stmt.setString(4, cliente.numero());

            stmt.executeUpdate();
            System.out.println("Cliente Salvo!");
        } catch (SQLException e){
            throw new IllegalArgumentException(e);
        }
    }
}