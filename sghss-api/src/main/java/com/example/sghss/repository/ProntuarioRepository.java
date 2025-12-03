package com.example.sghss.repository;

import com.example.sghss.entity.Prontuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProntuarioRepository extends JpaRepository<Prontuario, Long> {

    List<Prontuario> findByPacienteIdPacienteOrderByDataHoraDesc(Long idPaciente);
}
