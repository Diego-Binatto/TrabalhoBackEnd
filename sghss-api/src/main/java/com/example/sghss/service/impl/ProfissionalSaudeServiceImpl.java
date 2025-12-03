package com.example.sghss.service.impl;

import com.example.sghss.entity.ProfissionalSaude;
import com.example.sghss.repository.ProfissionalSaudeRepository;
import com.example.sghss.service.ProfissionalSaudeService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProfissionalSaudeServiceImpl implements ProfissionalSaudeService {

    private final ProfissionalSaudeRepository repo;

    public ProfissionalSaudeServiceImpl(ProfissionalSaudeRepository repo) {
        this.repo = repo;
    }

    @Override
    @Transactional
    public ProfissionalSaude criar(ProfissionalSaude profissional) {
        return repo.save(profissional);
    }

    @Override
    @Transactional
    public ProfissionalSaude atualizar(Long id, ProfissionalSaude profissional) {
        ProfissionalSaude atual = repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Profissional n\u00e3o encontrado"));
        atual.setNome(profissional.getNome());
        atual.setEspecialidade(profissional.getEspecialidade());
        return repo.save(atual);
    }

    @Override
    @Transactional
    public void deletar(Long id) {
        repo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public ProfissionalSaude buscar(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Profissional n\u00e3o encontrado"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProfissionalSaude> listar() {
        return repo.findAll();
    }
}
