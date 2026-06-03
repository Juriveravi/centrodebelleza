package com.tdea.centrodebelleza.controller;

import com.tdea.centrodebelleza.dto.LoginDTO;
import com.tdea.centrodebelleza.dto.RegistroUsuarioDTO;
import com.tdea.centrodebelleza.entity.Usuario;
import com.tdea.centrodebelleza.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UsuarioService usuarioService;

    public AuthController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/register")
    public Usuario registrar(
            @RequestBody RegistroUsuarioDTO dto) {

        return usuarioService.registrar(dto);
    }
    @PostMapping("/login")
public Usuario login(
        @RequestBody LoginDTO dto) {

    return usuarioService.login(dto);
}
}