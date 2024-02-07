/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package grupoestudios2;

/**
 *
 * @author santiagotene
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConsultaMysql {
    public static void main(String[] args) {
        Connection conn = null;
        try {
            // Establecer la conexión con la base de datos
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/sma_grupo", "root", "");

            // Comprobar si la conexión fue exitosa
            if (conn != null) {
                System.out.println("Conexión establecida correctamente.");

                // Ejecutar una consulta simple para comprobar la conexión
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT 1");

                // Imprimir el resultado de la consulta
                while (rs.next()) {
                    int result = rs.getInt(1);
                    System.out.println("Resultado de la consulta: " + result);
                }
            }
        } catch (SQLException e) {
            // Manejar cualquier error que ocurra durante la conexión o la consulta
            System.err.println("Error al conectar a la base de datos: " + e.getMessage());
        } finally {
            // Cerrar la conexión al finalizar
            try {
                if (conn != null) {
                    conn.close();
                    System.out.println("Conexión cerrada.");
                }
            } catch (SQLException e) {
                System.err.println("Error al cerrar la conexión: " + e.getMessage());
            }
        }
    }
}
