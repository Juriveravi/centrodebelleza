package com.tdea.centrodebelleza.hateoas;

import com.tdea.centrodebelleza.controller.ServicioController;
import com.tdea.centrodebelleza.entity.Servicio;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class ServicioModelAssembler
        implements RepresentationModelAssembler<Servicio, EntityModel<Servicio>> {

    @Override
    public EntityModel<Servicio> toModel(Servicio servicio) {

        return EntityModel.of(
                servicio,

                linkTo(
                        methodOn(ServicioController.class)
                                .buscarPorId(servicio.getId())
                ).withSelfRel(),

                linkTo(
                        methodOn(ServicioController.class)
                                .listar()
                ).withRel("todos-los-servicios")
        );
    }
}