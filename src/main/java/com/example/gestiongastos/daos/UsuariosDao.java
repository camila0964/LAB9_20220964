package com.example.gestiongastos.daos;

import com.example.gestiongastos.beans.Usuarios;
import java.sql.*;
import java.util.ArrayList;

public class UsuariosDao extends BaseDao{

    // Método para el inicio de sesión
    public Usuarios validarUsuarioPasswordHashed(String email, String passwordTextoPlano) {
        String sql = "SELECT * FROM usuarios WHERE correo = ? AND pass = sha2(?,256)";
        Usuarios usuario = null; // Empezamos asumiendo que no existe

        try(Connection connection = getConection();
            PreparedStatement pstmt = connection.prepareStatement(sql)){
            pstmt.setString(1, email);
            pstmt.setString(2, passwordTextoPlano);

            try(ResultSet rs = pstmt.executeQuery()){
                if(rs.next()){
                    // Construimos el objeto Usuario con los datos de la BD
                    usuario = new Usuarios();
                    usuario.setIdUsuarios(rs.getInt("idusuarios"));
                    usuario.setNombre(rs.getString("nombre"));
                    usuario.setApellido(rs.getString("apellido"));
                    usuario.setPass(rs.getString("pass"));
                    usuario.setDni(rs.getString("dni"));
                    usuario.setCorreo(rs.getString("correo"));

                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return usuario;
    }

    public ArrayList<Usuarios> listarUsuarios(int idUsuarios){
        ArrayList<Usuarios> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios WHERE idusuarios = ?";
        try (Connection conn = getConection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idUsuarios);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Usuarios u = new Usuarios();
                    u.setNombre(rs.getString("nombre"));
                    u.setApellido(rs.getString("apellido"));
                    u.setPass(rs.getString("pass"));
                    u.setDni(rs.getString("dni"));
                    u.setCorreo(rs.getString("correo"));
                    lista.add(u);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar las tareas del usuario en la base de datos", e);
        }
        return lista;
    }

    public void registrarUsuarios(Usuarios u) {
        String sql = "INSERT INTO usuarios (nombre,apellido, pass, dni, correo) VALUES (?, ?, ?,?,?)";
        try (Connection conn = getConection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, u.getNombre());
            pstmt.setString(2, u.getApellido());
            pstmt.setString(3, u.getPass());
            pstmt.setString(4, u.getDni());
            pstmt.setString(5, u.getCorreo());


            pstmt.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void borrarUsuario(int id){
        String sql = "DELETE FROM usuarios WHERE idusuarios = ?";
        try (Connection conn = getConection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
