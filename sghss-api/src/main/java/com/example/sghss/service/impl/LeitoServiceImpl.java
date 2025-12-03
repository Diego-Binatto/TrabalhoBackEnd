
package com.example.sghss.service.impl;

import com.example.sghss.entity.Leito;
import com.example.sghss.repository.LeitoRepository;
import com.example.sghss.service.LeitoService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeitoServiceImpl implements LeitoService {

    private final LeitoRepository repo;

    public LeitoServiceImpl(LeitoRepository repo) {
        this.repo = repo;
    }

    @Override
    public Leito cadastrar(Leito l) {
        return repo.save(l);
    }

    @Override
    public Leito atualizar(Long id, Leito l) {
        Leito atual = repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Leito não encontrado"));
        atual.setNumero(l.getNumero());
        atual.setStatus(l.getStatus());
        atual.setDescricao(l.getDescricao());
        return repo.save(atual);
    }

    @Override
    public void deletar(Long id) {
        repo.deleteById(id);
    }

    @Override
    public List<Leito> listarTodos() {
        return repo.findAll();
    }

    @Override
    public List<Leito> listarPorStatus(Leito.StatusLeito status) {
        return repo.findAll().stream()
                .filter(l -> l.getStatus() == status)
                .toList();
    }

    @Override
    public Leito atualizarStatus(Long id, Leito.StatusLeito status) {
        Leito l = repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Leito não encontrado"));
        l.setStatus(status);
        return repo.save(l);
    }
}
