package org.example.model;

public class usuarios {
    private int id_usuario;
    private String nombre;
    private String apellido1;
    private String apellido2;
    private String documento;
    private String correo;
    private String contrasea;

    public usuarios() {
    }

    public usuarios(String apellido1, String apellido2, String contrasea, String correo, String documento, int id_usuario, String nombre) {
        this.apellido1 = apellido1;
        this.apellido2 = apellido2;
        this.contrasea = contrasea;
        this.correo = correo;
        this.documento = documento;
        this.id_usuario = id_usuario;
        this.nombre = nombre;
    }

    public String getApellido1() {
        return apellido1;
    }

    public void setApellido1(String apellido1) {
        this.apellido1 = apellido1;
    }

    public String getApellido2() {
        return apellido2;
    }

    public void setApellido2(String apellido2) {
        this.apellido2 = apellido2;
    }

    public String getContrasea() {
        return contrasea;
    }

    public void setContrasea(String contrasea) {
        this.contrasea = contrasea;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "usuarios{" +
                "apellido1='" + apellido1 + '\'' +
                ", id_usuario=" + id_usuario +
                ", nombre='" + nombre + '\'' +
                ", apellido2='" + apellido2 + '\'' +
                ", documento='" + documento + '\'' +
                ", correo='" + correo + '\'' +
                ", contrasea='" + contrasea + '\'' +
                '}';
    }
}
