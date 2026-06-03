package com.tdea.centrodebelleza.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.tdea.centrodebelleza.enums.EstadoUsuario;
import com.tdea.centrodebelleza.enums.RolUsuario;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Usuario registrado en la plataforma.
 */
@Entity
@Table(name = "usuarios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private String apellido;

    @Column(unique = true, nullable = false)
    private String correo;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String contrasena;

    private String telefono;

    @Enumerated(EnumType.STRING)
    private RolUsuario rol;

    @Enumerated(EnumType.STRING)
    private EstadoUsuario estado;

}