package com.tdea.centrodebelleza.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * Datos necesarios para registrar una cita.
 */
@Getter
@Setter
@NoArgsConstructor
public class CrearCitaDTO {

    private Long clienteId;

    private Long servicioId;

    private LocalDateTime fechaHoraInicio;

}