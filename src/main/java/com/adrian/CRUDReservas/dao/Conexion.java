package com.adrian.CRUDReservas.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String URL = "jdbc:mysql://localhost:3306/crudreservas";
    private static final String USER = "root";
    private static final String PASS = "";

    public static Connection conectar() {
        Connection con = null;
        try {
            // Carga el driver (opcional en versiones nuevas, pero recomendable)
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Conexión establecida con éxito.");
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
        return con;
    }
}