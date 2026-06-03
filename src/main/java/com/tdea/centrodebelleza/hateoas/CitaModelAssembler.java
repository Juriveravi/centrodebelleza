package com.tdea.centrodebelleza.hateoas;

import com.tdea.centrodebelleza.controller.CitaController;
import com.tdea.centrodebelleza.entity.Cita;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class CitaModelAssembler
        implements RepresentationModelAssembler<Cita, EntityModel<Cita>> {

    @Override
    public EntityModel<Cita> toModel(Cita cita) {

        return EntityModel.of(
                cita,

                linkTo(
                        methodOn(CitaController.class)
                                .buscarPorId(cita.getId())
                ).withSelfRel(),

                linkTo(
                        methodOn(CitaController.class)
                                .listar()
                ).withRel("todas-las-citas")
        );
    }
}