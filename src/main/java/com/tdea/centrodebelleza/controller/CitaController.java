package com.tdea.centrodebelleza.controller;

import com.tdea.centrodebelleza.dto.CrearCitaDTO;
import com.tdea.centrodebelleza.entity.Cita;
import com.tdea.centrodebelleza.service.CitaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/citas")
public class CitaController {

    private final CitaService citaService;

    public CitaController(CitaService citaService) {
        this.citaService = citaService;
    }

    @PostMapping
    public Cita crear(@RequestBody CrearCitaDTO dto) {
        return citaService.crear(dto);
    }

    @GetMapping
    public List<Cita> listar() {
        return citaService.listar();
    }

    @GetMapping("/{id}")
    public Cita buscarPorId(@PathVariable Long id) {

        return citaService.buscarPorId(id);
    }

    @PatchMapping("/{id}/cancelar")
    public String cancelar(@PathVariable Long id) {

        citaService.cancelar(id);

        return "Cita cancelada correctamente";
    }
}