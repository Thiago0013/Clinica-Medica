package org.example.sql;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseManager {
    private static final String url = "jdbc:mysql://localhost:3306/Clinica";
    private static final String user = "root";
    private static final String pass = "password";

    public static Connection ConnectarSQL(){
        try{
            return DriverManager.getConnection(url, user, pass);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}