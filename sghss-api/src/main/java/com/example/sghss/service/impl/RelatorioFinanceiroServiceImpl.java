
package com.example.sghss.service.impl;

import com.example.sghss.dto.RelatorioFinanceiroDTO;
import com.example.sghss.entity.Consulta;
import com.example.sghss.entity.Exame;
import com.example.sghss.entity.Internacao;
import com.example.sghss.repository.ConsultaRepository;
import com.example.sghss.repository.ExameRepository;
import com.example.sghss.repository.InternacaoRepository;
import com.example.sghss.service.RelatorioFinanceiroService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class RelatorioFinanceiroServiceImpl implements RelatorioFinanceiroService {

    private final ConsultaRepository consultaRepo;
    private final ExameRepository exameRepo;
    private final InternacaoRepository internacaoRepo;

    // Valores fictícios para fins acadêmicos
    private static final BigDecimal VALOR_CONSULTA = new BigDecimal("150.00");
    private static final BigDecimal VALOR_EXAME = new BigDecimal("80.00");
    private static final BigDecimal VALOR_INTERNACAO = new BigDecimal("500.00");

    public RelatorioFinanceiroServiceImpl(ConsultaRepository consultaRepo,
                                          ExameRepository exameRepo,
                                          InternacaoRepository internacaoRepo) {
        this.consultaRepo = consultaRepo;
        this.exameRepo = exameRepo;
        this.internacaoRepo = internacaoRepo;
    }

    @Override
    public RelatorioFinanceiroDTO gerar(LocalDate inicio, LocalDate fim) {

        List<Consulta> consultas = consultaRepo.findAll().stream()
                .filter(c -> c.getDataHora() != null &&
                        !c.getDataHora().toLocalDate().isBefore(inicio) &&
                        !c.getDataHora().toLocalDate().isAfter(fim))
                .toList();

        List<Exame> exames = exameRepo.findAll().stream()
                .filter(e -> e.getDataHora() != null &&
                        !e.getDataHora().toLocalDate().isBefore(inicio) &&
                        !e.getDataHora().toLocalDate().isAfter(fim))
                .toList();

        List<Internacao> internacoes = internacaoRepo.findAll().stream()
                .filter(i -> i.getEntrada() != null &&
                        !i.getEntrada().toLocalDate().isBefore(inicio) &&
                        !i.getEntrada().toLocalDate().isAfter(fim))
                .toList();

        RelatorioFinanceiroDTO dto = new RelatorioFinanceiroDTO();
        dto.setDataInicio(inicio);
        dto.setDataFim(fim);

        long totalConsultas = consultas.size();
        long totalExames = exames.size();
        long totalInternacoes = internacoes.size();

        dto.setTotalConsultas(totalConsultas);
        dto.setTotalExames(totalExames);
        dto.setTotalInternacoes(totalInternacoes);

        BigDecimal fatConsultas = VALOR_CONSULTA.multiply(BigDecimal.valueOf(totalConsultas));
        BigDecimal fatExames = VALOR_EXAME.multiply(BigDecimal.valueOf(totalExames));
        BigDecimal fatInternacoes = VALOR_INTERNACAO.multiply(BigDecimal.valueOf(totalInternacoes));

        dto.setFaturamentoConsultas(fatConsultas);
        dto.setFaturamentoExames(fatExames);
        dto.setFaturamentoInternacoes(fatInternacoes);
        dto.setFaturamentoTotal(fatConsultas.add(fatExames).add(fatInternacoes));

        return dto;
    }
}
