package com.empresa.prueba;

import com.empresa.util.ConexionPool;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

/*
Clase para practicar operaciones DDL y DML con JDBC usando HikariCP
Incluye:
INSERT, UPDATE, DELETE y SELECT sobre la tabla proyectos
 */

public class ProyectosJDBC {

    public static void main(String[] args) {

        // Obtenemos la conexión del pool
        try (Connection conn = ConexionPool.getConnection()) {

            // --------------------
            // Insertar tres proyectos con PreparedStatement
            // --------------------
            String sqlInsert = "INSERT INTO proyectos(nombre, presupuesto) VALUES (?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sqlInsert)) {

                // Proyecto A
                ps.setString(1, "Proyecto A");
                ps.setDouble(2, 10000.00);
                ps.executeUpdate();

                // Proyecto B
                ps.setString(1, "Proyecto B");
                ps.setDouble(2, 20000.00);
                ps.executeUpdate();

                // Proyecto C
                ps.setString(1, "Proyecto C");
                ps.setDouble(2, 15000.00);
                ps.executeUpdate();
            }

            // --------------------
            // Actualizar presupuesto de Proyecto B
            // --------------------
            String sqlUpdate = "UPDATE proyectos SET presupuesto = ? WHERE nombre = ?";
            try (PreparedStatement ps = conn.prepareStatement(sqlUpdate)) {
                ps.setDouble(1, 25000.00); // Nuevo presupuesto
                ps.setString(2, "Proyecto B");
                ps.executeUpdate();
            }

            // --------------------
            // Eliminar Proyecto C por id
            // --------------------
            String sqlDelete = "DELETE FROM proyectos WHERE id = ?";
            try (PreparedStatement ps = conn.prepareStatement(sqlDelete)) {
                ps.setInt(1, 3); // id del proyecto a eliminar
                ps.executeUpdate();
            }

            // --------------------
            // Listar todos los proyectos
            // --------------------
            String sqlSelect = "SELECT * FROM proyectos";
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sqlSelect)) {

                System.out.println("---- LISTA DE PROYECTOS ----");
                while (rs.next()) {
                    System.out.println(
                            rs.getInt("id") + " - " +
                            rs.getString("nombre") + " - " +
                            rs.getDouble("presupuesto")
                    );
                }
            }

        } catch (Exception e) {
            System.out.println("Error en operaciones con proyectos: " + e.getMessage());
        }
    }
}
