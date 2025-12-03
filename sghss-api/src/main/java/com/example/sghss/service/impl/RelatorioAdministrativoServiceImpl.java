
package com.example.sghss.service.impl;

import com.example.sghss.dto.RelatorioAdministrativoDTO;
import com.example.sghss.entity.Internacao;
import com.example.sghss.entity.Leito;
import com.example.sghss.repository.*;
import com.example.sghss.service.RelatorioAdministrativoService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class RelatorioAdministrativoServiceImpl implements RelatorioAdministrativoService {

    private final PacienteRepository pacienteRepo;
    private final ProfissionalSaudeRepository profissionalRepo;
    private final ConsultaRepository consultaRepo;
    private final ExameRepository exameRepo;
    private final InternacaoRepository internacaoRepo;
    private final LeitoRepository leitoRepo;

    public RelatorioAdministrativoServiceImpl(PacienteRepository pacienteRepo,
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
    public RelatorioAdministrativoDTO gerar() {
        RelatorioAdministrativoDTO dto = new RelatorioAdministrativoDTO();

        dto.setTotalPacientes(pacienteRepo.count());
        dto.setTotalProfissionais(profissionalRepo.count());
        dto.setTotalConsultas(consultaRepo.count());
        dto.setTotalExames(exameRepo.count());

        LocalDate hoje = LocalDate.now();
        long consultasHoje = consultaRepo.findAll().stream()
                .filter(c -> c.getDataHora() != null &&
                        c.getDataHora().toLocalDate().isEqual(hoje))
                .count();
        dto.setTotalConsultasHoje(consultasHoje);

        long internacoesAtivas = internacaoRepo.findAll().stream()
                .filter(i -> i.getAlta() == null)
                .count();
        dto.setTotalInternacoesAtivas(internacoesAtivas);

        var leitos = leitoRepo.findAll();
        dto.setTotalLeitos(leitos.size());
        dto.setLeitosDisponiveis(leitos.stream().filter(l -> l.getStatus() == Leito.StatusLeito.DISPONIVEL).count());
        dto.setLeitosOcupados(leitos.stream().filter(l -> l.getStatus() == Leito.StatusLeito.OCUPADO).count());
        dto.setLeitosManutencao(leitos.stream().filter(l -> l.getStatus() == Leito.StatusLeito.MANUTENCAO).count());

        return dto;
    }
}
