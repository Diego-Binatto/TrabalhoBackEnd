
package com.example.sghss.service.impl;

import com.example.sghss.dto.ConsultaRequestDTO;
import com.example.sghss.dto.ConsultaResponseDTO;
import com.example.sghss.entity.Consulta;
import com.example.sghss.entity.Paciente;
import com.example.sghss.entity.ProfissionalSaude;
import com.example.sghss.repository.ConsultaRepository;
import com.example.sghss.repository.PacienteRepository;
import com.example.sghss.repository.ProfissionalSaudeRepository;
import com.example.sghss.service.ConsultaService;
import com.example.sghss.service.NotificacaoService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ConsultaServiceImpl implements ConsultaService {

    private final ConsultaRepository consultaRepo;
    private final PacienteRepository pacienteRepo;
    private final ProfissionalSaudeRepository profissionalRepo;
    private final NotificacaoService notificacaoService;

    public ConsultaServiceImpl(ConsultaRepository consultaRepo,
                               PacienteRepository pacienteRepo,
                               ProfissionalSaudeRepository profissionalRepo,
                               NotificacaoService notificacaoService) {
        this.consultaRepo = consultaRepo;
        this.pacienteRepo = pacienteRepo;
        this.profissionalRepo = profissionalRepo;
        this.notificacaoService = notificacaoService;
    }

    @Override
    @Transactional
    public ConsultaResponseDTO agendar(ConsultaRequestDTO dto) {
        Paciente p = pacienteRepo.findById(dto.getIdPaciente())
                .orElseThrow(() -> new EntityNotFoundException("Paciente não encontrado"));
        ProfissionalSaude prof = profissionalRepo.findById(dto.getIdProfissional())
                .orElseThrow(() -> new EntityNotFoundException("Profissional não encontrado"));

        Consulta c = new Consulta();
        c.setPaciente(p);
        c.setProfissional(prof);
        c.setDataHora(dto.getDataHora());
        c.setTipo(dto.getTipo());

        consultaRepo.save(c);

        // Notificação automática
        String msg = "Sua consulta com " + prof.getNome() + " foi agendada para " + dto.getDataHora();
        notificacaoService.notificarPaciente(p.getIdPaciente(), "EMAIL", msg);

        return toDTO(c);
    }

    @Override
    @Transactional
    public ConsultaResponseDTO confirmar(Long idConsulta) {
        Consulta c = consultaRepo.findById(idConsulta)
                .orElseThrow(() -> new EntityNotFoundException("Consulta não encontrada"));
        c.setStatus(Consulta.StatusConsulta.CONFIRMADA);
        consultaRepo.save(c);

        String msg = "Sua consulta em " + c.getDataHora() + " foi confirmada.";
        notificacaoService.notificarPaciente(c.getPaciente().getIdPaciente(), "EMAIL", msg);

        return toDTO(c);
    }

    @Override
    @Transactional
    public ConsultaResponseDTO cancelar(Long idConsulta) {
        Consulta c = consultaRepo.findById(idConsulta)
                .orElseThrow(() -> new EntityNotFoundException("Consulta não encontrada"));
        c.setStatus(Consulta.StatusConsulta.CANCELADA);
        consultaRepo.save(c);

        String msg = "Sua consulta em " + c.getDataHora() + " foi cancelada.";
        notificacaoService.notificarPaciente(c.getPaciente().getIdPaciente(), "EMAIL", msg);

        return toDTO(c);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ConsultaResponseDTO> listarPorPaciente(Long idPaciente) {
        return consultaRepo.findByPacienteIdPaciente(idPaciente).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    private ConsultaResponseDTO toDTO(Consulta c) {
        ConsultaResponseDTO dto = new ConsultaResponseDTO();
        dto.setIdConsulta(c.getIdConsulta());
        dto.setIdPaciente(c.getPaciente().getIdPaciente());
        dto.setIdProfissional(c.getProfissional().getIdProfissional());
        dto.setNomePaciente(c.getPaciente().getNome());
        dto.setNomeProfissional(c.getProfissional().getNome());
        dto.setDataHora(c.getDataHora());
        dto.setStatus(c.getStatus().name());
        dto.setTipo(c.getTipo());
        return dto;
    }
}
