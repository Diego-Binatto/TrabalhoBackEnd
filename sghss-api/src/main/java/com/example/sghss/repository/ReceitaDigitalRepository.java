package com.example.sghss.repository;

import com.example.sghss.entity.ReceitaDigital;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReceitaDigitalRepository extends JpaRepository<ReceitaDigital, Long> {
    ReceitaDigital findByTokenValidacao(String token);
    List<ReceitaDigital> findByPacienteIdPaciente(Long idPaciente);
}
