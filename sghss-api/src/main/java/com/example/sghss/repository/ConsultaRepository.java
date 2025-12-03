package com.example.sghss.repository;

import com.example.sghss.entity.Consulta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ConsultaRepository extends JpaRepository<Consulta, Long> {

    List<Consulta> findByPacienteIdPaciente(Long idPaciente);
    List<Consulta> findByProfissionalIdProfissionalAndDataHoraBetween(Long idProfissional, LocalDateTime inicio, LocalDateTime fim);
}
