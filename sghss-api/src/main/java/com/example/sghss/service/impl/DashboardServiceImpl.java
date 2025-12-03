package com.example.sghss.service.impl;

import com.example.sghss.dto.RelatorioDashboardDTO;
import com.example.sghss.entity.Leito;
import com.example.sghss.repository.ConsultaRepository;
import com.example.sghss.repository.ExameRepository;
import com.example.sghss.repository.InternacaoRepository;
import com.example.sghss.repository.LeitoRepository;
import com.example.sghss.repository.PacienteRepository;
import com.example.sghss.repository.ProfissionalSaudeRepository;
import com.example.sghss.service.DashboardService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class DashboardServiceImpl implements DashboardService {

    private final PacienteRepository pacienteRepo;
    private final ProfissionalSaudeRepository profissionalRepo;
    private final ConsultaRepository consultaRepo;
    private final ExameRepository exameRepo;
    private final InternacaoRepository internacaoRepo;
    private final LeitoRepository leitoRepo;

    public DashboardServiceImpl(PacienteRepository pacienteRepo,
                                ProfissionalSaudeRepository profissionalRepo,
                                ConsultaRepository consultaRepo,
                                ExameRepository exameRepo,
                                InternacaoRepository internacaoRepo,
                                LeitoRepository leitoRepo) {
        this.pacienteRepo = pacienteRepo;
        this.profissionalRepo = profissionalRepo;
        this.consultaRepo = consultaRepo;
        this.exameRepo = exameRepo;
        this.internacaoRepo = internacaoRepo;
        this.leitoRepo = leitoRepo;
    }

    @Override
    public RelatorioDashboardDTO obterDashboardHoje() {
        LocalDate hoje = LocalDate.now();
        LocalDateTime ini = hoje.atStartOfDay();
        LocalDateTime fim = hoje.atTime(23, 59, 59);

        RelatorioDashboardDTO dto = new RelatorioDashboardDTO();
        dto.setPacientes(pacienteRepo.count());
        dto.setProfissionais(profissionalRepo.count());
        dto.setConsultasHoje(consultaRepo.count()); // simplificado
        dto.setExamesHoje(exameRepo.count());       // simplificado
        dto.setInternacoesAtivas(internacaoRepo.count());
        dto.setLeitosDisponiveis(leitoRepo.findByStatus(Leito.StatusLeito.DISPONIVEL).size());
        return dto;
    }
}
