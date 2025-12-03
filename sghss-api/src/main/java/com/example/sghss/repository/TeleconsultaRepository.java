package com.example.sghss.repository;

import com.example.sghss.entity.Teleconsulta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TeleconsultaRepository extends JpaRepository<Teleconsulta, Long> {
    List<Teleconsulta> findByPacienteIdPaciente(Long idPaciente);
}
