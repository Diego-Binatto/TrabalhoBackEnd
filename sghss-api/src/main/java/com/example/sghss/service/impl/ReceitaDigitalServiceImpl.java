package com.example.sghss.service.impl;

import com.example.sghss.entity.Paciente;
import com.example.sghss.entity.ProfissionalSaude;
import com.example.sghss.entity.ReceitaDigital;
import com.example.sghss.repository.PacienteRepository;
import com.example.sghss.repository.ProfissionalSaudeRepository;
import com.example.sghss.repository.ReceitaDigitalRepository;
import com.example.sghss.service.ReceitaDigitalService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;
import java.util.List;

@Service
public class ReceitaDigitalServiceImpl implements ReceitaDigitalService {

    private final ReceitaDigitalRepository receitaRepo;
    private final PacienteRepository pacienteRepo;
    private final ProfissionalSaudeRepository profissionalRepo;

    public ReceitaDigitalServiceImpl(
            ReceitaDigitalRepository receitaRepo,
            PacienteRepository pacienteRepo,
            ProfissionalSaudeRepository profissionalRepo) {
        this.receitaRepo = receitaRepo;
        this.pacienteRepo = pacienteRepo;
        this.profissionalRepo = profissionalRepo;
    }

    @Override
    public ReceitaDigital emitir(Long idPaciente, Long idProfissional, String medicacao, String dosagem) {

        Paciente paciente = pacienteRepo.findById(idPaciente)
                .orElseThrow(() -> new EntityNotFoundException("Paciente não encontrado"));

        ProfissionalSaude profissional = profissionalRepo.findById(idProfissional)
                .orElseThrow(() -> new EntityNotFoundException("Profissional não encontrado"));

        ReceitaDigital r = new ReceitaDigital();
        r.setPaciente(paciente);
        r.setProfissional(profissional);
        r.setMedicacao(medicacao);
        r.setDosagem(dosagem);
        r.setDataEmissao(LocalDateTime.now());

        String token = UUID.randomUUID().toString();
        r.setTokenValidacao(token);
        r.setUrlValidacao("https://meusistema.com/validar/receita/" + token);

        receitaRepo.save(r);

        return r;
    }

    @Override
    public ReceitaDigital buscarPorToken(String token) {
        ReceitaDigital r = receitaRepo.findByTokenValidacao(token);
        if (r == null) {
            throw new EntityNotFoundException("Receita não encontrada ou inválida");
        }
        return r;
    }

    @Override
    public List<ReceitaDigital> listarPorPaciente(Long idPaciente) {
        return receitaRepo.findByPacienteIdPaciente(idPaciente);
    }
}
