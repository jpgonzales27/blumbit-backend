package com.example.supermercado.controllers;

import com.example.supermercado.dtos.request.UsuarioRequest;
import com.example.supermercado.dtos.response.CustomResponse;
import com.example.supermercado.dtos.response.UsuarioResponse;
import com.example.supermercado.services.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/{id}")
//    public ResponseEntity<Optional<UsuarioResponse>> getUsuarioById(@PathVariable Long id) {
//        return ResponseEntity.status(HttpStatus.ACCEPTED).body(usuarioService.findUserById(id));
//    }public
    CustomResponse<UsuarioResponse> getUsuarioById(@PathVariable Long id) {
        return CustomResponse.<UsuarioResponse>success(usuarioService.findUserById(id));
    }

    @GetMapping
    public List<UsuarioResponse> getAllUsers() {
        return usuarioService.findAllUsers();
    }

    @PostMapping
    public ResponseEntity<UsuarioResponse> createUsuario(@Valid @RequestBody UsuarioRequest usuario) {
        UsuarioResponse savedUsuario = usuarioService.createUsuario(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUsuario);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioResponse> updateUsuario(@PathVariable Long id,@Valid @RequestBody UsuarioRequest usuario) {
        UsuarioResponse savedUsuarioUpdate = usuarioService.updateUsuario(id,usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUsuarioUpdate);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUsuario(@PathVariable Long id) {
        usuarioService.deleteUsuarioById(id);
        return ResponseEntity.noContent().build();
    }

}
