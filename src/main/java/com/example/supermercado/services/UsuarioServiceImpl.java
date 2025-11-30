package com.example.supermercado.services;

import com.example.supermercado.entities.Usuario;
import com.example.supermercado.repositories.UsuarioRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class UsuarioServiceImpl implements UsuarioService{

    private final UsuarioRepository usuarioRepository;

    @Override
    public List<Usuario> findAllUsers() {
        return usuarioRepository.findAll();
    }

    @Override
    public Optional<Usuario> findUserById(Long usuarioId) {
        return usuarioRepository.findById(usuarioId);
    }

    @Override
    public Usuario createUsuario(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    @Override
    public Usuario updateUsuario(Long usuarioId, Usuario usuario) {
        Usuario usuarioBD = usuarioRepository.findById(usuarioId).orElse(null);
        usuarioBD.setNombres(usuario.getNombres());
        usuarioBD.setApellidos(usuario.getApellidos());
        usuarioBD.setEmail(usuario.getEmail());
        usuarioBD.setDireccion(usuario.getDireccion());
        usuarioBD.setNacionalidad(usuario.getNacionalidad());
        return usuarioRepository.save(usuarioBD);
    }

    @Override
    public void deleteUsuarioById(Long usuarioId) {
        usuarioRepository.deleteById(usuarioId);
    }
}
