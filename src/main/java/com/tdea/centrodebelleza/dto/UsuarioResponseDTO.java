package com.tdea.centrodebelleza.dto;

import com.tdea.centrodebelleza.enums.EstadoUsuario;
import com.tdea.centrodebelleza.enums.RolUsuario;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class UsuarioResponseDTO {

    private Long id;

    private String nombre;

    private String apellido;

    private String correo;

    private String telefono;

    private RolUsuario rol;

    private EstadoUsuario estado;

}