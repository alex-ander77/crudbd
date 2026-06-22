package com.example.crudbd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String url = "jdbc:postgresql://localhost:5432/Clinica_db";
    private static final String usuario = "postgres";
    private static final String clave = "Pocoyoxd2003";

    public static Connection getConexion() throws SQLException {
        return DriverManager.getConnection(url, usuario, clave);
    }
}
