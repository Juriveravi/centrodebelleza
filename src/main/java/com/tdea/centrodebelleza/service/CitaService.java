package com.tdea.centrodebelleza.service;

import com.tdea.centrodebelleza.dto.CrearCitaDTO;
import com.tdea.centrodebelleza.entity.Cita;
import com.tdea.centrodebelleza.entity.Servicio;
import com.tdea.centrodebelleza.entity.Usuario;
import com.tdea.centrodebelleza.enums.EstadoCita;
import com.tdea.centrodebelleza.repository.CitaRepository;
import com.tdea.centrodebelleza.repository.ServicioRepository;
import com.tdea.centrodebelleza.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class CitaService {

    private final CitaRepository citaRepository;
    private final UsuarioRepository usuarioRepository;
    private final ServicioRepository servicioRepository;

    public CitaService(
            CitaRepository citaRepository,
            UsuarioRepository usuarioRepository,
            ServicioRepository servicioRepository) {

        this.citaRepository = citaRepository;
        this.usuarioRepository = usuarioRepository;
        this.servicioRepository = servicioRepository;
    }

    public Cita crear(CrearCitaDTO dto) {

        Usuario cliente = usuarioRepository.findById(dto.getClienteId())
                .orElseThrow(() ->
                        new RuntimeException("Cliente no encontrado"));

        Servicio servicio = servicioRepository.findById(dto.getServicioId())
                .orElseThrow(() ->
                        new RuntimeException("Servicio no encontrado"));

        LocalDateTime inicio = dto.getFechaHoraInicio();

        LocalDateTime fin = inicio.plusMinutes(
                servicio.getDuracionMinutos()
        );

        validarCruceHorario(inicio, fin);

        Cita cita = new Cita();

        cita.setCodigoReserva(
                "CB-" + UUID.randomUUID()
                        .toString()
                        .substring(0, 8)
                        .toUpperCase()
        );

        cita.setFechaHoraInicio(inicio);
        cita.setFechaHoraFin(fin);
        cita.setEstado(EstadoCita.PENDIENTE);
        cita.setCliente(cliente);
        cita.setServicio(servicio);

        return citaRepository.save(cita);
    }

    private void validarCruceHorario(
            LocalDateTime inicio,
            LocalDateTime fin) {

        List<Cita> citasExistentes =
                citaRepository.findAll();

        boolean hayCruce = citasExistentes.stream()
                .anyMatch(cita ->
                        inicio.isBefore(cita.getFechaHoraFin())
                                && fin.isAfter(cita.getFechaHoraInicio()));

        if (hayCruce) {
            throw new RuntimeException(
                    "Ya existe una cita en ese horario");
        }
    }

    public List<Cita> listar() {
        return citaRepository.findAll();
    }

    public void cancelar(Long id) {

        Cita cita = citaRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Cita no encontrada"));

        cita.setEstado(EstadoCita.CANCELADA);

        citaRepository.save(cita);
    }
    public Cita buscarPorId(Long id) {

    return citaRepository.findById(id)
            .orElseThrow(() ->
                    new RuntimeException("Cita no encontrada"));
}
}