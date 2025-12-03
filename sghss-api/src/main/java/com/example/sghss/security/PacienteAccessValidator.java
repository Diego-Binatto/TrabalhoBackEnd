package com.example.sghss.security;

import com.example.sghss.entity.Paciente;
import com.example.sghss.repository.ConsultaRepository;
import com.example.sghss.repository.ExameRepository;
import com.example.sghss.repository.PacienteRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class PacienteAccessValidator {

    private final PacienteRepository pacienteRepository;
    private final ConsultaRepository consultaRepository;
    private final ExameRepository exameRepository;

    public PacienteAccessValidator(PacienteRepository pacienteRepository,
                                   ConsultaRepository consultaRepository,
                                   ExameRepository exameRepository) {
        this.pacienteRepository = pacienteRepository;
        this.consultaRepository = consultaRepository;
        this.exameRepository = exameRepository;
    }

    /**
     * Permite acesso apenas ao próprio prontuário/consultas/exames quando perfil for PACIENTE.
     * Para outros perfis (MEDICO/ADMIN/RECEPCIONISTA), não aplica restrição adicional.
     */
    public void validarAcessoAoPaciente(Long idPaciente) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) return;

        boolean isPaciente = auth.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(a -> a.equals("ROLE_PACIENTE"));

        if (!isPaciente) {
            return;
        }

        Paciente paciente = pacienteRepository.findByUsuarioUsername(auth.getName())
                .orElseThrow(() -> new AccessDeniedException("Paciente não vinculado ao usuário autenticado"));

        if (!paciente.getIdPaciente().equals(idPaciente)) {
            throw new AccessDeniedException("Acesso negado a dados de outro paciente");
        }
    }

    public void validarConsultaDoPaciente(Long idConsulta) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) return;

        boolean isPaciente = auth.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(a -> a.equals("ROLE_PACIENTE"));
        if (!isPaciente) return;

        var consulta = consultaRepository.findById(idConsulta)
                .orElseThrow(() -> new AccessDeniedException("Consulta não encontrada"));

        var paciente = pacienteRepository.findByUsuarioUsername(auth.getName())
                .orElseThrow(() -> new AccessDeniedException("Paciente não vinculado ao usuário autenticado"));

        if (!consulta.getPaciente().getIdPaciente().equals(paciente.getIdPaciente())) {
            throw new AccessDeniedException("Acesso negado a consulta de outro paciente");
        }
    }

    public void validarExameDoPaciente(Long idExame) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) return;

        boolean isPaciente = auth.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(a -> a.equals("ROLE_PACIENTE"));
        if (!isPaciente) return;

        var exame = exameRepository.findById(idExame)
                .orElseThrow(() -> new AccessDeniedException("Exame não encontrado"));

        var paciente = pacienteRepository.findByUsuarioUsername(auth.getName())
                .orElseThrow(() -> new AccessDeniedException("Paciente não vinculado ao usuário autenticado"));

        if (!exame.getPaciente().getIdPaciente().equals(paciente.getIdPaciente())) {
            throw new AccessDeniedException("Acesso negado a exame de outro paciente");
        }
    }
}
