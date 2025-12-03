package com.example.sghss.service;

import com.example.sghss.entity.ProfissionalSaude;

import java.util.List;

public interface ProfissionalSaudeService {
    ProfissionalSaude criar(ProfissionalSaude profissional);
    ProfissionalSaude atualizar(Long id, ProfissionalSaude profissional);
    void deletar(Long id);
    ProfissionalSaude buscar(Long id);
    List<ProfissionalSaude> listar();
}
