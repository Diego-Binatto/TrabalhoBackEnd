package com.example.sghss.service.impl;

import com.example.sghss.dto.FiltroDataDTO;
import com.example.sghss.dto.RelatorioClinicoDTO;
import com.example.sghss.repository.InternacaoRepository;
import com.example.sghss.repository.PacienteRepository;
import com.example.sghss.repository.ReceitaDigitalRepository;
import com.example.sghss.repository.ConsultaRepository;
import com.example.sghss.repository.ExameRepository;
import com.example.sghss.service.RelatorioClinicoService;
import org.springframework.stereotype.Service;

@Service
public class RelatorioClinicoServiceImpl implements RelatorioClinicoService {

    private final InternacaoRepository internacaoRepo;
    private final ReceitaDigitalRepository receitaRepo;
    private final PacienteRepository pacienteRepo;
    private final ConsultaRepository consultaRepo;
    private final ExameRepository exameRepo;

    public RelatorioClinicoServiceImpl(InternacaoRepository internacaoRepo,
                                       ReceitaDigitalRepository receitaRepo,
                                       PacienteRepository pacienteRepo,
                                       ConsultaRepository consultaRepo,
                                       ExameRepository exameRepo) {
        this.internacaoRepo = internacaoRepo;
        this.receitaRepo = receitaRepo;
        this.pacienteRepo = pacienteRepo;
        this.consultaRepo = consultaRepo;
        this.exameRepo = exameRepo;
    }

    @Override
    public RelatorioClinicoDTO gerar(FiltroDataDTO filtro) {
        RelatorioClinicoDTO dto = new RelatorioClinicoDTO();
        dto.setTotalInternacoes(internacaoRepo.count());
        dto.setTotalReceitasDigitais(receitaRepo.count());
        dto.setTotalPacientesAtivos(pacienteRepo.count());
        dto.setTotalConsultas(consultaRepo.count());
        dto.setTotalExames(exameRepo.count());
        return dto;
    }
}
