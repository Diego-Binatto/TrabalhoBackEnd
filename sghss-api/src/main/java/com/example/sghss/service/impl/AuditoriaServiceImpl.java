package com.example.sghss.service.impl;

import com.example.sghss.entity.Auditoria;
import com.example.sghss.repository.AuditoriaRepository;
import com.example.sghss.service.AuditoriaService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuditoriaServiceImpl implements AuditoriaService {

    private final AuditoriaRepository repo;

    public AuditoriaServiceImpl(AuditoriaRepository repo) {
        this.repo = repo;
    }

    @Override
    public void registrar(Auditoria auditoria) {
        auditoria.setDataHora(LocalDateTime.now());
        repo.save(auditoria);
    }
}
