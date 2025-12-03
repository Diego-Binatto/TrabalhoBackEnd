
package com.example.sghss.service.impl;

import com.example.sghss.entity.Paciente;
import com.example.sghss.entity.Prontuario;
import com.example.sghss.entity.ProfissionalSaude;
import com.example.sghss.repository.PacienteRepository;
import com.example.sghss.repository.ProntuarioRepository;
import com.example.sghss.repository.ProfissionalSaudeRepository;
import com.example.sghss.service.ProntuarioService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProntuarioServiceImpl implements ProntuarioService {

    private final ProntuarioRepository prontuarioRepo;
    private final PacienteRepository pacienteRepo;
    private final ProfissionalSaudeRepository profissionalRepo;

    public ProntuarioServiceImpl(ProntuarioRepository prontuarioRepo,
                                 PacienteRepository pacienteRepo,
                                 ProfissionalSaudeRepository profissionalRepo) {
        this.prontuarioRepo = prontuarioRepo;
        this.pacienteRepo = pacienteRepo;
        this.profissionalRepo = profissionalRepo;
    }

    @Override
    @Transactional
    public Prontuario adicionarAnotacaoManual(Long idPaciente, Long idProfissional, String titulo, String anotacao) {
        Paciente paciente = pacienteRepo.findById(idPaciente)
                .orElseThrow(() -> new EntityNotFoundException("Paciente não encontrado"));
        ProfissionalSaude prof = profissionalRepo.findById(idProfissional)
                .orElseThrow(() -> new EntityNotFoundException("Profissional não encontrado"));

        Prontuario p = new Prontuario();
        p.setPaciente(paciente);
        p.setProfissional(prof);
        p.setTitulo(titulo);
        p.setAnotacao(anotacao);
        p.setDataHora(LocalDateTime.now());
        p.setTipoRegistro(Prontuario.TipoRegistro.EVOLUCAO);
        return prontuarioRepo.save(p);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Prontuario> listarPorPaciente(Long idPaciente) {
        return prontuarioRepo.findByPacienteIdPacienteOrderByDataHoraDesc(idPaciente);
    }
}
