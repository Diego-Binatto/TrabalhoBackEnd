package com.example.sghss.repository;

import com.example.sghss.entity.Internacao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface InternacaoRepository extends JpaRepository<Internacao, Long> {
    Optional<Internacao> findByPacienteIdPacienteAndAltaIsNull(Long idPaciente);
}
