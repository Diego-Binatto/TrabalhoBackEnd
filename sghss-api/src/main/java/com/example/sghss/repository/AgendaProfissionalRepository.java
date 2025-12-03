package com.example.sghss.repository;

import com.example.sghss.entity.AgendaProfissional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.DayOfWeek;
import java.util.List;

public interface AgendaProfissionalRepository extends JpaRepository<AgendaProfissional, Long> {

    List<AgendaProfissional> findByProfissionalSaudeIdProfissionalAndDiaSemana(Long idProfissional, DayOfWeek diaSemana);
}
