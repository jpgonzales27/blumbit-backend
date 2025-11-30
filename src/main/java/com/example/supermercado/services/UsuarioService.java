package com.example.supermercado.services;

import com.example.supermercado.entities.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioService {

    List<Usuario> findAllUsers();
    Optional<Usuario> findUserById(Long usuarioId);
    Usuario createUsuario(Usuario usuario);
    Usuario updateUsuario(Long usuarioId ,Usuario usuario);
    void deleteUsuarioById(Long usuarioId);

}
