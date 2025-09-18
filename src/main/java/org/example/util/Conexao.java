package org.example.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    public static final String URL = "jdbc:mysql://localhost:3306/Prova78pratica?useSSL=false&serverTimezone=UTC";
    public static final String USER = "root";
    public static final String PW = "mysqlPW";

    public static Connection conectar() throws SQLException{
        return DriverManager.getConnection(URL, USER, PW);
    }
}
