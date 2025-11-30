package com.example.supermercado.services;

import com.example.supermercado.dtos.request.UsuarioRequest;
import com.example.supermercado.dtos.response.UsuarioResponse;
import com.example.supermercado.entities.Usuario;
import com.example.supermercado.exceptions.NotFoundByIdException;
import com.example.supermercado.repositories.UsuarioRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;

    @Override
    public List<UsuarioResponse> findAllUsers() {

        // FORMA TRADICIONAL
//        try {
//            List<UsuarioResponse> usuarioResponses = new ArrayList<>();
//            List<Usuario> usuarios = usuarioRepository.findAll();
//            for(Usuario usuario : usuarios) {
//                usuarioResponses.add(UsuarioResponse.fromEntity(usuario))
//            }
//            return usuarioResponses;
//        } catch (Exception e) {
//            throw new RuntimeException("No se pudo recuperar los usuarios");
//        }

        //USANDO LAMBDAS Y STREAMS
        return usuarioRepository.findAll().stream()
//                .map( usuario -> UsuarioResponse.fromEntity(usuario)).toList();
                .map(usuario -> UsuarioResponse.fromEntity(usuario)).collect(Collectors.toList());
    }

    @Override
    public Optional<UsuarioResponse> findUserById(Long usuarioId) {
        try {
            Usuario usuario = usuarioRepository.findById(usuarioId).orElse(null);
            if (usuario == null) {
                throw new NotFoundByIdException("No se encontro un usuario con el id ingresado");
            }
            return Optional.ofNullable(UsuarioResponse.fromEntity(usuario));
        } catch (Exception e) {
            throw e;
        }
    }

    @Override
    public UsuarioResponse createUsuario(UsuarioRequest usuarioRequest) {
        Usuario usuario = UsuarioRequest.toEntity(usuarioRequest);
        return UsuarioResponse.fromEntity(usuarioRepository.save(usuario));
    }

    @Override
    public UsuarioResponse updateUsuario(Long usuarioId, UsuarioRequest usuarioRequest) {
        Usuario usuarioBD = usuarioRepository.findById(usuarioId).orElse(null);
        if (usuarioBD != null) {
            Usuario usuarioEntity = UsuarioRequest.toEntity(usuarioRequest);
            usuarioBD.setNombres(usuarioEntity.getNombres());
            usuarioBD.setApellidos(usuarioEntity.getApellidos());
            usuarioBD.setEmail(usuarioEntity.getEmail());
            usuarioBD.setDireccion(usuarioEntity.getDireccion());
            usuarioBD.setNacionalidad(usuarioEntity.getNacionalidad());
            return UsuarioResponse.fromEntity(usuarioRepository.save(usuarioBD));
        }
        {
            throw new NotFoundByIdException("No se encontro un usuario con el id ingresado");
        }
    }

    @Override
    public void deleteUsuarioById(Long usuarioId) {
        Usuario usuarioBD = usuarioRepository.findById(usuarioId).orElse(null);
        if (usuarioBD != null) {
            usuarioRepository.deleteById(usuarioId);
        } else {
            throw new NotFoundByIdException("Error al eliminar el usuario");
        }
    }
}
