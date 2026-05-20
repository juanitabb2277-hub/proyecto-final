package org.example.dao;

import org.example.model.usuarios;

import java.util.List;

public interface usuariosDAO {
    public void insertarUsuario(usuarios usuario);
    public void actualizarUsuario(usuarios usuario);
    public void eliminarUsuario(int id_usuario);
    public usuarios buscarUsuario(int id_usuario);
    public List<usuarios> listarUsuarios();
}
