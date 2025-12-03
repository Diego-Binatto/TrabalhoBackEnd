
package com.example.sghss.service.impl;

import com.example.sghss.entity.*;
import com.example.sghss.repository.*;
import com.example.sghss.service.InternacaoService;
import com.example.sghss.service.ProntuarioService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class InternacaoServiceImpl implements InternacaoService {

    private final InternacaoRepository internacaoRepo;
    private final PacienteRepository pacienteRepo;
    private final ProfissionalSaudeRepository profissionalRepo;
    private final LeitoRepository leitoRepo;
    private final ProntuarioService prontuarioService;

    public InternacaoServiceImpl(InternacaoRepository internacaoRepo,
                                 PacienteRepository pacienteRepo,
                                 ProfissionalSaudeRepository profissionalRepo,
                                 LeitoRepository leitoRepo,
                                 ProntuarioService prontuarioService) {
        this.internacaoRepo = internacaoRepo;
        this.pacienteRepo = pacienteRepo;
        this.profissionalRepo = profissionalRepo;
        this.leitoRepo = leitoRepo;
        this.prontuarioService = prontuarioService;
    }

    @Override
    @Transactional
    public Internacao internar(Long idPaciente, Long idLeito, Long idProfissional, String motivo) {

        Paciente paciente = pacienteRepo.findById(idPaciente)
                .orElseThrow(() -> new EntityNotFoundException("Paciente não encontrado"));

        internacaoRepo.findByPacienteIdPacienteAndAltaIsNull(idPaciente)
                .ifPresent(i -> { throw new IllegalStateException("Paciente já possui internação ativa"); });

        Leito leito = leitoRepo.findById(idLeito)
                .orElseThrow(() -> new EntityNotFoundException("Leito não encontrado"));

        if (leito.getStatus() == Leito.StatusLeito.MANUTENCAO)
            throw new IllegalStateException("Leito em manutenção");

        if (leito.getStatus() == Leito.StatusLeito.OCUPADO)
            throw new IllegalStateException("Leito já está ocupado");

        ProfissionalSaude prof = profissionalRepo.findById(idProfissional)
                .orElseThrow(() -> new EntityNotFoundException("Profissional não encontrado"));

        Internacao internacao = new Internacao();
        internacao.setPaciente(paciente);
        internacao.setLeito(leito);
        internacao.setProfissional(prof);
        internacao.setEntrada(LocalDateTime.now());
        internacao.setMotivo(motivo);

        leito.setStatus(Leito.StatusLeito.OCUPADO);
        leitoRepo.save(leito);

        internacao = internacaoRepo.save(internacao);

        // registrar evolução no prontuário automaticamente
        prontuarioService.adicionarAnotacaoManual(
                paciente.getIdPaciente(),
                prof.getIdProfissional(),
                "Internação",
                "Paciente internado. Motivo: " + motivo
        );

        return internacao;
    }

    @Override
    @Transactional
    public Internacao alta(Long idInternacao, String resumoAlta) {
        Internacao internacao = internacaoRepo.findById(idInternacao)
                .orElseThrow(() -> new EntityNotFoundException("Internação não encontrada"));

        if (internacao.getAlta() != null)
            throw new IllegalStateException("Internação já possui alta");

        internacao.setAlta(LocalDateTime.now());

        Leito leito = internacao.getLeito();
        leito.setStatus(Leito.StatusLeito.DISPONIVEL);
        leitoRepo.save(leito);

        internacao = internacaoRepo.save(internacao);

        // registrar evolução no prontuário automaticamente
        prontuarioService.adicionarAnotacaoManual(
                internacao.getPaciente().getIdPaciente(),
                internacao.getProfissional().getIdProfissional(),
                "Alta Hospitalar",
                "Paciente recebeu alta. Resumo: " + resumoAlta
        );

        return internacao;
    }

    @Override
    public List<Internacao> listarAtivas() {
        return internacaoRepo.findAll()
                .stream()
                .filter(i -> i.getAlta() == null)
                .toList();
    }

    @Override
    public List<Internacao> listarPorPaciente(Long idPaciente) {
        return internacaoRepo.findAll()
                .stream()
                .filter(i -> i.getPaciente().getIdPaciente().equals(idPaciente))
                .toList();
    }
}

// Movimentação adicionada automaticamente
