package com.tdea.centrodebelleza.service;

import com.tdea.centrodebelleza.entity.Servicio;
import com.tdea.centrodebelleza.repository.ServicioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicioService {

    private final ServicioRepository servicioRepository;

    public ServicioService(ServicioRepository servicioRepository) {
        this.servicioRepository = servicioRepository;
    }

    public Servicio crear(Servicio servicio) {
        return servicioRepository.save(servicio);
    }

    public List<Servicio> listar() {
        return servicioRepository.findAll();
    }

    public Servicio buscarPorId(Long id) {
        return servicioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Servicio no encontrado"));
    }

    public Servicio actualizar(Long id, Servicio servicioActualizado) {

        Servicio servicio = buscarPorId(id);

        servicio.setNombre(servicioActualizado.getNombre());
        servicio.setDescripcion(servicioActualizado.getDescripcion());
        servicio.setDuracionMinutos(servicioActualizado.getDuracionMinutos());
        servicio.setPrecio(servicioActualizado.getPrecio());
        servicio.setActivo(servicioActualizado.getActivo());

        return servicioRepository.save(servicio);
    }

    public void eliminar(Long id) {
        servicioRepository.deleteById(id);
    }
}