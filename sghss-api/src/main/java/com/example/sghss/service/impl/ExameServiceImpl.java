package com.example.sghss.service.impl;

import com.example.sghss.dto.ExameRequestDTO;
import com.example.sghss.dto.ExameResponseDTO;
import com.example.sghss.entity.Exame;
import com.example.sghss.entity.Paciente;
import com.example.sghss.repository.ExameRepository;
import com.example.sghss.repository.PacienteRepository;
import com.example.sghss.service.ExameService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExameServiceImpl implements ExameService {

    private final ExameRepository exameRepo;
    private final PacienteRepository pacienteRepo;

    public ExameServiceImpl(ExameRepository exameRepo, PacienteRepository pacienteRepo) {
        this.exameRepo = exameRepo;
        this.pacienteRepo = pacienteRepo;
    }

    @Override
    @Transactional
    public ExameResponseDTO solicitar(ExameRequestDTO dto) {
        Paciente p = pacienteRepo.findById(dto.getIdPaciente())
                .orElseThrow(() -> new EntityNotFoundException("Paciente não encontrado"));

        Exame e = new Exame();
        e.setPaciente(p);
        e.setTipo(dto.getTipo());
        e.setDataHora(dto.getDataHora());
        exameRepo.save(e);

        return toDTO(e);
    }

    @Override
    @Transactional
    public ExameResponseDTO registrarLaudo(Long idExame, String laudo) {
        Exame e = exameRepo.findById(idExame)
                .orElseThrow(() -> new EntityNotFoundException("Exame não encontrado"));
        e.setLaudo(laudo);
        e.setStatus(Exame.StatusExame.REALIZADO);
        exameRepo.save(e);
        return toDTO(e);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ExameResponseDTO> listarPorPaciente(Long idPaciente) {
        return exameRepo.findByPacienteIdPaciente(idPaciente).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ExameResponseDTO cancelar(Long idExame) {
        Exame e = exameRepo.findById(idExame)
                .orElseThrow(() -> new EntityNotFoundException("Exame não encontrado"));
        if (e.getStatus() == Exame.StatusExame.REALIZADO) {
            throw new IllegalStateException("Exame ja realizado e não pode ser cancelado");
        }
        e.setStatus(Exame.StatusExame.CANCELADO);
        exameRepo.save(e);
        return toDTO(e);
    }

    private ExameResponseDTO toDTO(Exame e) {
        ExameResponseDTO dto = new ExameResponseDTO();
        dto.setIdExame(e.getIdExame());
        dto.setIdPaciente(e.getPaciente().getIdPaciente());
        dto.setNomePaciente(e.getPaciente().getNome());
        dto.setTipo(e.getTipo());
        dto.setLaudo(e.getLaudo());
        dto.setDataHora(e.getDataHora());
        dto.setStatus(e.getStatus().name());
        return dto;
    }
}
