package com.example.supermercado.services;

import com.example.supermercado.dtos.request.UsuarioRequest;
import com.example.supermercado.dtos.response.UsuarioResponse;
import com.example.supermercado.entities.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioService {

    List<UsuarioResponse> findAllUsers();
    Optional<UsuarioResponse> findUserById(Long usuarioId);
    UsuarioResponse  createUsuario(UsuarioRequest usuario);
    UsuarioResponse updateUsuario(Long usuarioId ,UsuarioRequest usuario);
    void deleteUsuarioById(Long usuarioId);

}
