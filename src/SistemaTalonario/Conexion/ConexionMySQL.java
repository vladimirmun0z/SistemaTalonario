 package SistemaTalonario.Conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ConexionMySQL {
    
    private final String user = "root";
    private final String password = "pa$$w0rd";
    private final String url = "jdbc:mysql://localhost:3306/sistematalonario";
    private final String driver = "com.mysql.cj.jdbc.Driver";
    private Connection con = null;
    
    public Connection getConexion() throws SQLException {
        try {
            Class.forName(driver);
            con = DriverManager.getConnection(url, this.user, this.password);
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println(e);
        }
        return con;
    }
    
    public void close() {
        try {
            if (con != null) {
                con.close();
            }
        } catch (SQLException ex) {
            Logger.getLogger(ConexionMySQL.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}