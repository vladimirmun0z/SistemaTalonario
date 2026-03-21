package SistemaTalonario;

import java.sql.Connection;
import java.sql.SQLException;
import SistemaTalonario.Conexion.ConexionMySQL;

public class SistemaTalonario {

    public static void main(String[] args) {
        // 1. Instanciamos tu clase de conexión
        ConexionMySQL conexion = new ConexionMySQL();
        
        try {
            // 2. Intentamos obtener la conexión
            Connection con = conexion.getConexion();
            
            // 3. Verificamos si la conexión fue exitosa
            if (con != null) {
                System.out.println("¡Conexión EXITOSA a la base de datos 'sistematalonario'!");
                
                // Cerramos la conexión (es una buena práctica)
                conexion.close();
                System.out.println("Conexión cerrada correctamente.");
            } else {
                System.out.println("Error: La conexión devolvió un valor nulo.");
            }
            
        } catch (SQLException e) {
            System.out.println("Ocurrió un error al intentar conectar:");
            e.printStackTrace();
        }
    }
}