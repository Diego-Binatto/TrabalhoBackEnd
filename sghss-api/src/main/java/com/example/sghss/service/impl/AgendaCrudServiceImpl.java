
package com.example.sghss.service.impl;

import com.example.sghss.entity.AgendaProfissional;
import com.example.sghss.repository.AgendaProfissionalRepository;
import com.example.sghss.service.AgendaCrudService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgendaCrudServiceImpl implements AgendaCrudService {

    private final AgendaProfissionalRepository repo;

    public AgendaCrudServiceImpl(AgendaProfissionalRepository repo) {
        this.repo = repo;
    }

    @Override
    public AgendaProfissional criar(AgendaProfissional agenda) {
        return repo.save(agenda);
    }

    @Override
    public AgendaProfissional atualizar(Long id, AgendaProfissional agenda) {
        AgendaProfissional atual = repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Agenda não encontrada"));

        atual.setDiaSemana(agenda.getDiaSemana());
        atual.setHoraInicio(agenda.getHoraInicio());
        atual.setHoraFim(agenda.getHoraFim());
        atual.setProfissionalSaude(agenda.getProfissionalSaude());

        return repo.save(atual);
    }

    @Override
    public void deletar(Long id) {
        repo.deleteById(id);
    }

    @Override
    public AgendaProfissional buscar(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Agenda não encontrada"));
    }

    @Override
    public List<AgendaProfissional> listarPorProfissional(Long idProfissional) {
        return repo.findAll().stream()
                .filter(a -> a.getProfissionalSaude().getIdProfissional().equals(idProfissional))
                .toList();
    }
}
