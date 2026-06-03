package com.tdea.centrodebelleza.controller;

import com.tdea.centrodebelleza.entity.Cita;
import com.tdea.centrodebelleza.hateoas.CitaModelAssembler;
import com.tdea.centrodebelleza.service.CitaService;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hateoas/citas")
public class HateoasCitaController {

    private final CitaService citaService;
    private final CitaModelAssembler assembler;

    public HateoasCitaController(
            CitaService citaService,
            CitaModelAssembler assembler) {

        this.citaService = citaService;
        this.assembler = assembler;
    }

    @GetMapping
    public CollectionModel<EntityModel<Cita>> listar() {

        List<EntityModel<Cita>> citas =
                citaService.listar()
                        .stream()
                        .map(assembler::toModel)
                        .toList();

        return CollectionModel.of(citas);
    }

    @GetMapping("/{id}")
    public EntityModel<Cita> buscarPorId(
            @PathVariable Long id) {

        return assembler.toModel(
                citaService.buscarPorId(id)
        );
    }
}