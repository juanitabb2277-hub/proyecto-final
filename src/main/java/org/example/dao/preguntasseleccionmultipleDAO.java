package org.example.dao;

import org.example.model.preguntasseleccionmultiple;

import java.util.List;

public interface preguntasseleccionmultipleDAO {
    public void insertarPreguntaSM(preguntasseleccionmultiple pregunta);
    public void actualizarPreguntaSM(preguntasseleccionmultiple pregunta);
    public void eliminarPreguntaSM(int id_pregunta_sm);
    public preguntasseleccionmultiple buscarPreguntaSM(int id_pregunta_sm);
    public List<preguntasseleccionmultiple> listarPreguntasSM();
}
