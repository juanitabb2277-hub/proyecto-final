package org.example.dao;

import org.example.model.preguntas;
import org.example.util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class preguntasDAOimpl implements preguntasDAO {

    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    @Override
    public void insertarPregunta(preguntas pregunta) {

        String sql = "insert into preguntas(pregunta, respuesta_correcta, justificacion, id_usuario) values(?,?,?,?)";

        try {

            con = ConexionBD.obtenerConexion();
            ps = con.prepareStatement(sql);

            ps.setString(1, pregunta.getPregunta());
            ps.setString(2, pregunta.getRespuesta_correcta());
            ps.setString(3, pregunta.getJustificacion());
            ps.setInt(4, pregunta.getId_usuario());

            ps.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void actualizarPregunta(preguntas pregunta) {

        String sql = "update preguntas set pregunta=?, respuesta_correcta=?, justificacion=?, id_usuario=? where id_pregunta=?";

        try {

            con = ConexionBD.obtenerConexion();
            ps = con.prepareStatement(sql);

            ps.setString(1, pregunta.getPregunta());
            ps.setString(2, pregunta.getRespuesta_correcta());
            ps.setString(3, pregunta.getJustificacion());
            ps.setInt(4, pregunta.getId_usuario());
            ps.setInt(5, pregunta.getId_pregunta());

            ps.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void eliminarPregunta(int id_pregunta) {

        String sql = "delete from preguntas where id_pregunta=?";

        try {

            con = ConexionBD.obtenerConexion();
            ps = con.prepareStatement(sql);

            ps.setInt(1, id_pregunta);

            ps.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public preguntas buscarPregunta(int id_pregunta) {

        preguntas pregunta = null;

        String sql = "select * from preguntas where id_pregunta=?";

        try {

            con = ConexionBD.obtenerConexion();
            ps = con.prepareStatement(sql);

            ps.setInt(1, id_pregunta);

            rs = ps.executeQuery();

            if (rs.next()) {

                pregunta = new preguntas();

                pregunta.setId_pregunta(rs.getInt("id_pregunta"));
                pregunta.setId_usuario(rs.getInt("id_usuario"));
                pregunta.setPregunta(rs.getString("pregunta"));
                pregunta.setRespuesta_correcta(rs.getString("respuesta_correcta"));
                pregunta.setJustificacion(rs.getString("justificacion"));
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return pregunta;
    }

    @Override
    public List<preguntas> listarPreguntas() {

        List<preguntas> lista = new ArrayList<>();

        String sql = "select * from preguntas";

        try {

            con = ConexionBD.obtenerConexion();
            ps = con.prepareStatement(sql);

            rs = ps.executeQuery();

            while (rs.next()) {

                preguntas pregunta = new preguntas();

                pregunta.setId_pregunta(rs.getInt("id_pregunta"));
                pregunta.setId_usuario(rs.getInt("id_usuario"));
                pregunta.setPregunta(rs.getString("pregunta"));
                pregunta.setRespuesta_correcta(rs.getString("respuesta_correcta"));
                pregunta.setJustificacion(rs.getString("justificacion"));

                lista.add(pregunta);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return lista;
    }
}