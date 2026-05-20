package org.example.dao;

import org.example.model.preguntas;

import java.util.List;

public interface preguntasDAO {
    public void insertarPregunta(preguntas pregunta);
    public void actualizarPregunta(preguntas pregunta);
    public void eliminarPregunta(int id_pregunta);
    public preguntas buscarPregunta(int id_pregunta);
    public List<preguntas> listarPreguntas();
}
