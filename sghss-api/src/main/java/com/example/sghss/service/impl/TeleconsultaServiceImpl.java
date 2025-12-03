
package com.example.sghss.service.impl;

import com.example.sghss.dto.TeleconsultaCreateDTO;
import com.example.sghss.dto.TeleconsultaFinishDTO;
import com.example.sghss.dto.TeleconsultaResponseDTO;
import com.example.sghss.entity.Paciente;
import com.example.sghss.entity.Prontuario;
import com.example.sghss.entity.ProfissionalSaude;
import com.example.sghss.entity.Teleconsulta;
import com.example.sghss.repository.PacienteRepository;
import com.example.sghss.repository.ProntuarioRepository;
import com.example.sghss.repository.ProfissionalSaudeRepository;
import com.example.sghss.repository.TeleconsultaRepository;
import com.example.sghss.service.NotificacaoService;
import com.example.sghss.service.TeleconsultaService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;

@Service
public class TeleconsultaServiceImpl implements TeleconsultaService {

    private final TeleconsultaRepository repo;
    private final PacienteRepository pacienteRepo;
    private final ProfissionalSaudeRepository profissionalRepo;
    private final ProntuarioRepository prontuarioRepo;
    private final NotificacaoService notificacaoService;

    public TeleconsultaServiceImpl(TeleconsultaRepository repo,
                                   PacienteRepository pacienteRepo,
                                   ProfissionalSaudeRepository profissionalRepo,
                                   ProntuarioRepository prontuarioRepo,
                                   NotificacaoService notificacaoService) {
        this.repo = repo;
        this.pacienteRepo = pacienteRepo;
        this.profissionalRepo = profissionalRepo;
        this.prontuarioRepo = prontuarioRepo;
        this.notificacaoService = notificacaoService;
    }

    @Override
    @Transactional
    public TeleconsultaResponseDTO iniciar(TeleconsultaCreateDTO dto) {
        Paciente paciente = pacienteRepo.findById(dto.getIdPaciente())
                .orElseThrow(() -> new EntityNotFoundException("Paciente não encontrado"));
        ProfissionalSaude profissional = profissionalRepo.findById(dto.getIdProfissional())
                .orElseThrow(() -> new EntityNotFoundException("Profissional não encontrado"));

        Teleconsulta t = new Teleconsulta();
        t.setPaciente(paciente);
        t.setProfissional(profissional);
        t.setInicio(LocalDateTime.now());
        t.setStatus(Teleconsulta.StatusTeleconsulta.EM_ANDAMENTO);
        t.setMotivo(dto.getMotivo());

        repo.save(t);

        String msg = "Sua teleconsulta com " + profissional.getNome() + " foi iniciada.";
        notificacaoService.notificarPaciente(paciente.getIdPaciente(), "EMAIL", msg);

        return toDTO(t);
    }

    @Override
    @Transactional
    public TeleconsultaResponseDTO finalizar(Long idTeleconsulta, TeleconsultaFinishDTO dto) {
        Teleconsulta t = repo.findById(idTeleconsulta)
                .orElseThrow(() -> new EntityNotFoundException("Teleconsulta não encontrada"));

        if (t.getStatus() == Teleconsulta.StatusTeleconsulta.FINALIZADA) {
            throw new IllegalStateException("Teleconsulta já finalizada");
        }

        t.setFim(LocalDateTime.now());
        t.setDuracaoMinutos(Duration.between(t.getInicio(), t.getFim()).toMinutes());
        t.setStatus(Teleconsulta.StatusTeleconsulta.FINALIZADA);
        repo.save(t);

        Prontuario p = new Prontuario();
        p.setPaciente(t.getPaciente());
        p.setProfissional(t.getProfissional());
        p.setDataHora(LocalDateTime.now());
        p.setTitulo("Teleconsulta");
        p.setTipoRegistro(Prontuario.TipoRegistro.EVOLUCAO);
        p.setAnotacao("Resumo da teleconsulta: " + dto.getResumo());
        prontuarioRepo.save(p);

        String msg = "Sua teleconsulta foi finalizada. Profissional: " + t.getProfissional().getNome();
        notificacaoService.notificarPaciente(t.getPaciente().getIdPaciente(), "EMAIL", msg);

        return toDTO(t);
    }

    private TeleconsultaResponseDTO toDTO(Teleconsulta t) {
        TeleconsultaResponseDTO dto = new TeleconsultaResponseDTO();
        dto.setIdTeleconsulta(t.getIdTeleconsulta());
        dto.setProfissional(t.getProfissional().getNome());
        dto.setPaciente(t.getPaciente().getNome());
        dto.setInicio(t.getInicio());
        dto.setFim(t.getFim());
        dto.setDuracaoMinutos(t.getDuracaoMinutos());
        dto.setStatus(t.getStatus().name());
        dto.setMotivo(t.getMotivo());
        return dto;
    }
}
