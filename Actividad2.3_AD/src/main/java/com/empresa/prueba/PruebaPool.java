package com.empresa.prueba;

import com.empresa.util.ConexionPool;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

// Clase para probar que el pool de conexiones funciona
public class PruebaPool {

    public static void main(String[] args) {

        // Pedimos 3 conexiones distintas del pool usando try-with-resources
        try (Connection conn1 = ConexionPool.getConnection();
             Connection conn2 = ConexionPool.getConnection();
             Connection conn3 = ConexionPool.getConnection()) {

            // Listamos los empleados usando cada conexión
            listarEmpleados(conn1, "Conexión 1");
            listarEmpleados(conn2, "Conexión 2");
            listarEmpleados(conn3, "Conexión 3");

        } catch (Exception e) {
            System.out.println("Error en la prueba del pool: " + e.getMessage());
        } finally {
            // Cerramos el pool al final de la ejecución
            ConexionPool.cerrarPool();
        }
    }

    // Metodo que recibe una conexión y el nombre para imprimir los empleados
    private static void listarEmpleados(Connection conn, String nombreConexion) {
        String sql = "SELECT nombre, salario FROM empleados"; // Consulta SQL

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) { // Ejecutamos la consulta

            System.out.println("-- " + nombreConexion + " --");

            // Recorremos los resultados
            while (rs.next()) {
                System.out.println(rs.getString("nombre") + " - " + rs.getDouble("salario"));
            }

        } catch (Exception e) {
            System.out.println("Error al listar empleados: " + e.getMessage());
        }
    }
}