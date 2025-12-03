package com.example.sghss.repository;

import com.example.sghss.entity.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
    boolean existsByCpf(String cpf);
    Optional<Paciente> findByUsuarioUsername(String username);
}
