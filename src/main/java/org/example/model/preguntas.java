package org.example.model;

public class preguntas {
    private int id_pregunta;
    private int id_usuario;
    private String pregunta;
    private String respuesta_correcta;
    private String justificacion;

    public preguntas() {
    }

    public preguntas(int id_pregunta, int id_usuario, String justificacion, String pregunta, String respuesta_correcta) {
        this.id_pregunta = id_pregunta;
        this.id_usuario = id_usuario;
        this.justificacion = justificacion;
        this.pregunta = pregunta;
        this.respuesta_correcta = respuesta_correcta;
    }

    public int getId_pregunta() {
        return id_pregunta;
    }

    public void setId_pregunta(int id_pregunta) {
        this.id_pregunta = id_pregunta;
    }

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String getJustificacion() {
        return justificacion;
    }

    public void setJustificacion(String justificacion) {
        this.justificacion = justificacion;
    }

    public String getPregunta() {
        return pregunta;
    }

    public void setPregunta(String pregunta) {
        this.pregunta = pregunta;
    }

    public String getRespuesta_correcta() {
        return respuesta_correcta;
    }

    public void setRespuesta_correcta(String respuesta_correcta) {
        this.respuesta_correcta = respuesta_correcta;
    }

    @Override
    public String toString() {
        return "preguntas{" +
                "id_pregunta=" + id_pregunta +
                ", id_usuario=" + id_usuario +
                ", pregunta='" + pregunta + '\'' +
                ", respuesta_correcta='" + respuesta_correcta + '\'' +
                ", justificacion='" + justificacion + '\'' +
                '}';
    }
}
