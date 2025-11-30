package com.example.supermercado.repositories;

import com.example.supermercado.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario,Long> {

    Optional<Usuario> findByDocumentoIdentidad(String documentoIdentidad);

    //JPQL
    @Query("SELECT u FROM Usuario u WHERE u.genero = 'FEMENINO'")
    List<Usuario> findUsuariosCustom();

    //QUERY SQL NATIVO
    @Query( value = "SELECT * FROM usuarios WHERE genero = 'FEMENINO'", nativeQuery = true)
    List<Usuario> findUsuariosCustom2();
}
