package org.example.dao;

import org.example.model.preguntasseleccionmultiple;
import org.example.util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class preguntasseleccionmultipleDAOimpl implements preguntasseleccionmultipleDAO {

    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    @Override
    public void insertarPreguntaSM(preguntasseleccionmultiple pregunta) {

        String sql = "insert into preguntasseleccionmultiple(opcion_a, opcion_b, opcion_c, opcion_d, respuesta_correcta, justificacion, id_usuario) values(?,?,?,?,?,?,?)";

        try {

            con = ConexionBD.obtenerConexion();
            ps = con.prepareStatement(sql);

            ps.setString(1, pregunta.getOpcion_a());
            ps.setString(2, pregunta.getOpcion_b());
            ps.setString(3, pregunta.getOpcion_c());
            ps.setString(4, pregunta.getOpcion_d());
            ps.setString(5, pregunta.getRespuesta_correcta());
            ps.setString(6, pregunta.getJustificacion());
            ps.setInt(7, pregunta.getId_usuario());

            ps.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void actualizarPreguntaSM(preguntasseleccionmultiple pregunta) {

        String sql = "update preguntasseleccionmultiple set opcion_a=?, opcion_b=?, opcion_c=?, opcion_d=?, respuesta_correcta=?, justificacion=?, id_usuario=? where id_pregunta_sm=?";

        try {

            con = ConexionBD.obtenerConexion();
            ps = con.prepareStatement(sql);

            ps.setString(1, pregunta.getOpcion_a());
            ps.setString(2, pregunta.getOpcion_b());
            ps.setString(3, pregunta.getOpcion_c());
            ps.setString(4, pregunta.getOpcion_d());
            ps.setString(5, pregunta.getRespuesta_correcta());
            ps.setString(6, pregunta.getJustificacion());
            ps.setInt(7, pregunta.getId_usuario());
            ps.setInt(8, pregunta.getId_pregunta_sm());

            ps.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void eliminarPreguntaSM(int id_pregunta_sm) {

        String sql = "delete from preguntasseleccionmultiple where id_pregunta_sm=?";

        try {

            con = ConexionBD.obtenerConexion();
            ps = con.prepareStatement(sql);

            ps.setInt(1, id_pregunta_sm);

            ps.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public preguntasseleccionmultiple buscarPreguntaSM(int id_pregunta_sm) {

        preguntasseleccionmultiple pregunta = null;

        String sql = "select * from preguntasseleccionmultiple where id_pregunta_sm=?";

        try {

            con = ConexionBD.obtenerConexion();
            ps = con.prepareStatement(sql);

            ps.setInt(1, id_pregunta_sm);

            rs = ps.executeQuery();

            if (rs.next()) {

                pregunta = new preguntasseleccionmultiple();

                pregunta.setId_pregunta_sm(rs.getInt("id_pregunta_sm"));
                pregunta.setId_usuario(rs.getInt("id_usuario"));
                pregunta.setOpcion_a(rs.getString("opcion_a"));
                pregunta.setOpcion_b(rs.getString("opcion_b"));
                pregunta.setOpcion_c(rs.getString("opcion_c"));
                pregunta.setOpcion_d(rs.getString("opcion_d"));
                pregunta.setRespuesta_correcta(rs.getString("respuesta_correcta"));
                pregunta.setJustificacion(rs.getString("justificacion"));
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return pregunta;
    }

    @Override
    public List<preguntasseleccionmultiple> listarPreguntasSM() {

        List<preguntasseleccionmultiple> lista = new ArrayList<>();

        String sql = "select * from preguntasseleccionmultiple";

        try {

            con = ConexionBD.obtenerConexion();
            ps = con.prepareStatement(sql);

            rs = ps.executeQuery();

            while (rs.next()) {

                preguntasseleccionmultiple pregunta = new preguntasseleccionmultiple();

                pregunta.setId_pregunta_sm(rs.getInt("id_pregunta_sm"));
                pregunta.setId_usuario(rs.getInt("id_usuario"));
                pregunta.setOpcion_a(rs.getString("opcion_a"));
                pregunta.setOpcion_b(rs.getString("opcion_b"));
                pregunta.setOpcion_c(rs.getString("opcion_c"));
                pregunta.setOpcion_d(rs.getString("opcion_d"));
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
