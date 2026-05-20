package org.example.dao;

import org.example.model.usuarios;
import org.example.util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class usuariosDAOimpl implements usuariosDAO {

    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    @Override
    public void insertarUsuario(usuarios usuario) {

        String sql = "insert into usuarios(nombre, apellido1, apellido2, documento, correo, contraseña) values(?,?,?,?,?,?)";

        try {

            con = ConexionBD.obtenerConexion();
            ps = con.prepareStatement(sql);

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getApellido1());
            ps.setString(3, usuario.getApellido2());
            ps.setString(4, usuario.getDocumento());
            ps.setString(5, usuario.getCorreo());
            ps.setString(6, usuario.getContrasea());

            ps.executeUpdate();

            System.out.println("usuario insertado");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void actualizarUsuario(usuarios usuario) {

        String sql = "update usuarios set nombre=?, apellido1=?, apellido2=?, documento=?, correo=?, contraseña=? where id_usuario=?";

        try {

            con = ConexionBD.obtenerConexion();
            ps = con.prepareStatement(sql);

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getApellido1());
            ps.setString(3, usuario.getApellido2());
            ps.setString(4, usuario.getDocumento());
            ps.setString(5, usuario.getCorreo());
            ps.setString(6, usuario.getContrasea());

            ps.setInt(7, usuario.getId_usuario());

            ps.executeUpdate();

            System.out.println("usuario actualizado");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void eliminarUsuario(int id_usuario) {

        String sql = "delete from usuarios where id_usuario=?";

        try {

            con = ConexionBD.obtenerConexion();
            ps = con.prepareStatement(sql);

            ps.setInt(1, id_usuario);

            ps.executeUpdate();

            System.out.println("usuario eliminado");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public usuarios buscarUsuario(int id_usuario) {

        usuarios usuario = null;

        String sql = "select * from usuarios where id_usuario=?";

        try {

            con = ConexionBD.obtenerConexion();
            ps = con.prepareStatement(sql);

            ps.setInt(1, id_usuario);

            rs = ps.executeQuery();

            if (rs.next()) {

                usuario = new usuarios();

                usuario.setId_usuario(rs.getInt("id_usuario"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setApellido1(rs.getString("apellido1"));
                usuario.setApellido2(rs.getString("apellido2"));
                usuario.setDocumento(rs.getString("documento"));
                usuario.setCorreo(rs.getString("correo"));
                usuario.setContrasea(rs.getString("contraseña"));
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return usuario;
    }

    @Override
    public List<usuarios> listarUsuarios() {

        List<usuarios> lista = new ArrayList<>();

        String sql = "select * from usuarios";

        try {

            con = ConexionBD.obtenerConexion();
            ps = con.prepareStatement(sql);

            rs = ps.executeQuery();

            while (rs.next()) {

                usuarios usuario = new usuarios();

                usuario.setId_usuario(rs.getInt("id_usuario"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setApellido1(rs.getString("apellido1"));
                usuario.setApellido2(rs.getString("apellido2"));
                usuario.setDocumento(rs.getString("documento"));
                usuario.setCorreo(rs.getString("correo"));
                usuario.setContrasea(rs.getString("contraseña"));

                lista.add(usuario);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return lista;
    }
}