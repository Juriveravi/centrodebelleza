package com.tdea.centrodebelleza.repository;

import com.tdea.centrodebelleza.entity.Cita;
import com.tdea.centrodebelleza.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface CitaRepository extends JpaRepository<Cita, Long> {

    List<Cita> findByCliente(Usuario cliente);

    List<Cita> findByFechaHoraInicioBetween(
            LocalDateTime inicio,
            LocalDateTime fin
    );

}