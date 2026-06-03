package com.tdea.centrodebelleza.service;

import com.tdea.centrodebelleza.entity.Usuario;
import com.tdea.centrodebelleza.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import com.tdea.centrodebelleza.dto.LoginDTO;
import com.tdea.centrodebelleza.dto.RegistroUsuarioDTO;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

public Usuario registrar(RegistroUsuarioDTO dto) {

    if (usuarioRepository.existsByCorreo(dto.getCorreo())) {
        throw new RuntimeException("El correo ya está registrado");
    }

    Usuario usuario = new Usuario();

    usuario.setNombre(dto.getNombre());
    usuario.setApellido(dto.getApellido());
    usuario.setCorreo(dto.getCorreo());
    usuario.setContrasena(dto.getContrasena());
    usuario.setTelefono(dto.getTelefono());
    usuario.setRol(dto.getRol());
    usuario.setEstado(dto.getEstado());

    return usuarioRepository.save(usuario);
}


public Usuario login(LoginDTO dto) {

    Usuario usuario = usuarioRepository
            .findByCorreo(dto.getCorreo())
            .orElseThrow(() ->
                    new RuntimeException("Usuario no encontrado"));

    if (!usuario.getContrasena().equals(dto.getContrasena())) {
        throw new RuntimeException("Contraseña incorrecta");
    }

    return usuario;
}

}