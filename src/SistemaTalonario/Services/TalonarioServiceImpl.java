package SistemaTalonario.Services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import SistemaTalonario.Conexion.ConexionMySQL;
import SistemaTalonario.Model.Talonario;

public class TalonarioServiceImpl implements ITalonarioService {

    @Override
    public boolean guardar(Talonario talonario) {
        boolean hecho = false;
        ConexionMySQL conexion = new ConexionMySQL();
        Connection con = null;
        PreparedStatement ps = null;

        String sql = "INSERT INTO talonario(Carnet, Descripcion, fecha, estado) VALUES (?,?,?,?)";

        try {
            con = conexion.getConexion();
            ps = con.prepareStatement(sql);

            ps.setString(1, talonario.getDescripcion());
            ps.setString(2, talonario.getFecha());
            ps.setString(3, talonario.getEstado());
            ps.setString(4, talonario.getCarnet());

            ps.execute();
            hecho = true;

        } catch (SQLException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        } finally {
            cerrarConexiones(con, ps, null);
        }
        return hecho;
    }

    @Override
    public List<Talonario> recuperarTalonarios() {
        List<Talonario> listaTalonarios = new LinkedList<>();
        ConexionMySQL conexion = new ConexionMySQL();
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        String sql = "SELECT * FROM talonario";

        try {
            con = conexion.getConexion();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Talonario t = new Talonario();
                t.setId(rs.getInt("id"));
                t.setCarnet(rs.getString("Carnet"));
                t.setDescripcion(rs.getString("Descripcion"));
                t.setFecha(rs.getString("fecha"));
                t.setEstado(rs.getString("estado"));
                
                listaTalonarios.add(t);
            }

        } catch (SQLException e) {
            System.out.println("Error al recuperar lista: " + e.getMessage());
        } finally {
            cerrarConexiones(con, ps, rs);
        }
        return listaTalonarios;
    }

    @Override
    public Talonario recuperar(Talonario talonario) {
        Talonario t = null;
        ConexionMySQL conexion = new ConexionMySQL();
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        String sql = "SELECT * FROM talonario WHERE id = ?";

        try {
            con = conexion.getConexion();
            ps = con.prepareStatement(sql);
            ps.setInt(1, talonario.getId());
            rs = ps.executeQuery();

            if (rs.next()) {
                t = new Talonario();
                t.setId(rs.getInt("id"));
                t.setCarnet(rs.getString("Carnet"));
                t.setDescripcion(rs.getString("Descripcion"));
                t.setFecha(rs.getString("fecha"));
                t.setEstado(rs.getString("estado"));
            }

        } catch (SQLException e) {
            System.out.println("Error al recuperar registro: " + e.getMessage());
        } finally {
            cerrarConexiones(con, ps, rs);
        }
        return t;
    }

    @Override
    public boolean modificar(Talonario talonario) {
        boolean hecho = false;
        ConexionMySQL conexion = new ConexionMySQL();
        Connection con = null;
        PreparedStatement ps = null;

        String sql = "UPDATE talonario SET Carnet=?, Descripcion=?, fecha=?, estado=? WHERE id=?";

        try {
            con = conexion.getConexion();
            ps = con.prepareStatement(sql);

            ps.setString(1, talonario.getCarnet());
            ps.setString(2, talonario.getDescripcion());
            ps.setString(3, talonario.getFecha());
            ps.setString(4, talonario.getEstado());
            ps.setInt(5, talonario.getId());

            ps.execute();
            hecho = true;

        } catch (SQLException e) {
            System.out.println("Error al modificar: " + e.getMessage());
        } finally {
            cerrarConexiones(con, ps, null);
        }
        return hecho;
    }

    @Override
    public boolean eliminar(Talonario talonario) {
        boolean hecho = false;
        ConexionMySQL conexion = new ConexionMySQL();
        Connection con = null;
        PreparedStatement ps = null;

        String sql = "DELETE FROM talonario WHERE id=?";

        try {
            con = conexion.getConexion();
            ps = con.prepareStatement(sql);
            ps.setInt(1, talonario.getId());

            ps.execute();
            hecho = true;

        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        } finally {
            cerrarConexiones(con, ps, null);
        }
        return hecho;
    }

    private void cerrarConexiones(Connection con, PreparedStatement ps, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (con != null) con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}