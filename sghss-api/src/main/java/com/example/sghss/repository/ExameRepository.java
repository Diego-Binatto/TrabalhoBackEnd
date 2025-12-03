package com.example.sghss.repository;

import com.example.sghss.entity.Exame;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExameRepository extends JpaRepository<Exame, Long> {

    List<Exame> findByPacienteIdPaciente(Long idPaciente);
}
