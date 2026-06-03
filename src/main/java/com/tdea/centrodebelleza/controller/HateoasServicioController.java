package com.tdea.centrodebelleza.controller;

import com.tdea.centrodebelleza.entity.Servicio;
import com.tdea.centrodebelleza.hateoas.ServicioModelAssembler;
import com.tdea.centrodebelleza.service.ServicioService;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hateoas/servicios")
public class HateoasServicioController {

    private final ServicioService servicioService;
    private final ServicioModelAssembler assembler;

    public HateoasServicioController(
            ServicioService servicioService,
            ServicioModelAssembler assembler) {

        this.servicioService = servicioService;
        this.assembler = assembler;
    }

    @GetMapping
    public CollectionModel<EntityModel<Servicio>> listar() {

        List<EntityModel<Servicio>> servicios =
                servicioService.listar()
                        .stream()
                        .map(assembler::toModel)
                        .toList();

        return CollectionModel.of(servicios);
    }

    @GetMapping("/{id}")
    public EntityModel<Servicio> buscarPorId(
            @PathVariable Long id) {

        return assembler.toModel(
                servicioService.buscarPorId(id)
        );
    }
}