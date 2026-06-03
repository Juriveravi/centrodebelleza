package com.tdea.centrodebelleza.dto;

import com.tdea.centrodebelleza.enums.EstadoUsuario;
import com.tdea.centrodebelleza.enums.RolUsuario;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Datos necesarios para registrar un usuario.
 */
@Getter
@Setter
@NoArgsConstructor
public class RegistroUsuarioDTO {

    private String nombre;

    private String apellido;

    private String correo;

    private String contrasena;

    private String telefono;

    private RolUsuario rol;

    private EstadoUsuario estado;

}