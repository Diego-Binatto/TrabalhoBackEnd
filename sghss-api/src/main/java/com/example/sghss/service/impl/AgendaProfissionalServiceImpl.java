package com.example.sghss.service.impl;

import com.example.sghss.dto.AgendaSlotDTO;
import com.example.sghss.entity.AgendaProfissional;
import com.example.sghss.repository.AgendaProfissionalRepository;
import com.example.sghss.repository.ConsultaRepository;
import com.example.sghss.service.AgendaProfissionalService;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class AgendaProfissionalServiceImpl implements AgendaProfissionalService {

    private final AgendaProfissionalRepository repo;
    private final ConsultaRepository consultaRepo;

    public AgendaProfissionalServiceImpl(AgendaProfissionalRepository repo,
                                         ConsultaRepository consultaRepo) {
        this.repo = repo;
        this.consultaRepo = consultaRepo;
    }

    @Override
    public List<AgendaSlotDTO> listarSlotsLivres(Long idProfissional, LocalDateTime dia) {

        DayOfWeek dow = dia.getDayOfWeek();

        var agendas = repo.findByProfissionalSaudeIdProfissionalAndDiaSemana(idProfissional, dow);
        var consultas = consultaRepo.findByProfissionalIdProfissionalAndDataHoraBetween(
                idProfissional,
                dia.withHour(0).withMinute(0),
                dia.withHour(23).withMinute(59)
        );

        List<AgendaSlotDTO> slots = new ArrayList<>();

        for (AgendaProfissional a : agendas) {

            LocalDateTime atual = LocalDateTime.of(dia.toLocalDate(), a.getHoraInicio());
            LocalDateTime limite = LocalDateTime.of(dia.toLocalDate(), a.getHoraFim());

            while (!atual.plusMinutes(30).isAfter(limite)) {

                
                LocalDateTime inicioSlot = atual;
                LocalDateTime fimSlot = atual.plusMinutes(30);

                boolean ocupado = consultas.stream()
                        .anyMatch(c ->
                                !c.getDataHora().isBefore(inicioSlot)
                                        && c.getDataHora().isBefore(fimSlot)
                        );

                AgendaSlotDTO dto = new AgendaSlotDTO();
                dto.setInicio(inicioSlot);
                dto.setFim(fimSlot);
                dto.setOcupado(ocupado);
                slots.add(dto);

                
                atual = fimSlot;
            }
        }

        return slots;
    }
}
