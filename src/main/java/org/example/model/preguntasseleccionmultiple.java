package org.example.model;

public class preguntasseleccionmultiple {
    private int id_usuario;
    private int id_pregunta_sm;
    private String opcion_a;
    private String opcion_b;
    private String opcion_c;
    private String opcion_d;
    private String respuesta_correcta;
    private String justificacion;

    public preguntasseleccionmultiple() {
    }

    public preguntasseleccionmultiple(int id_pregunta_sm, int id_usuario, String justificacion, String opcion_a, String opcion_b, String opcion_c, String opcion_d, String respuesta_correcta) {
        this.id_pregunta_sm = id_pregunta_sm;
        this.id_usuario = id_usuario;
        this.justificacion = justificacion;
        this.opcion_a = opcion_a;
        this.opcion_b = opcion_b;
        this.opcion_c = opcion_c;
        this.opcion_d = opcion_d;
        this.respuesta_correcta = respuesta_correcta;
    }

    public int getId_pregunta_sm() {
        return id_pregunta_sm;
    }

    public void setId_pregunta_sm(int id_pregunta_sm) {
        this.id_pregunta_sm = id_pregunta_sm;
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

    public String getOpcion_a() {
        return opcion_a;
    }

    public void setOpcion_a(String opcion_a) {
        this.opcion_a = opcion_a;
    }

    public String getOpcion_b() {
        return opcion_b;
    }

    public void setOpcion_b(String opcion_b) {
        this.opcion_b = opcion_b;
    }

    public String getOpcion_c() {
        return opcion_c;
    }

    public void setOpcion_c(String opcion_c) {
        this.opcion_c = opcion_c;
    }

    public String getOpcion_d() {
        return opcion_d;
    }

    public void setOpcion_d(String opcion_d) {
        this.opcion_d = opcion_d;
    }

    public String getRespuesta_correcta() {
        return respuesta_correcta;
    }

    public void setRespuesta_correcta(String respuesta_correcta) {
        this.respuesta_correcta = respuesta_correcta;
    }

    @Override
    public String toString() {
        return "preguntasselecionmultiple{" +
                "id_pregunta_sm=" + id_pregunta_sm +
                ", id_usuario=" + id_usuario +
                ", opcion_a='" + opcion_a + '\'' +
                ", opcion_b='" + opcion_b + '\'' +
                ", opcion_c='" + opcion_c + '\'' +
                ", opcion_d='" + opcion_d + '\'' +
                ", respuesta_correcta='" + respuesta_correcta + '\'' +
                ", justificacion='" + justificacion + '\'' +
                '}';
    }
}
