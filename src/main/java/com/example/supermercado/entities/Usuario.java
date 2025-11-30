package com.example.supermercado.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;

    private String password;

    private LocalDate fechaNacimiento;

    private String nombres;

    private String apellidos;

    private String genero;

    private String telefono;

    private String direccion;

    private String documentoIdentidad;

    private String tipoDocumento;

    private String nacionalidad;

}
