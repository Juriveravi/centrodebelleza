package com.tdea.centrodebelleza.dto;

import com.tdea.centrodebelleza.enums.EstadoCita;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class CitaResponseDTO {

    private Long id;

    private String codigoReserva;

    private LocalDateTime fechaHoraInicio;

    private LocalDateTime fechaHoraFin;

    private EstadoCita estado;

    private String cliente;

    private String servicio;

}