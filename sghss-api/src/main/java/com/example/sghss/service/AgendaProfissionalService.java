package com.example.sghss.service;

import com.example.sghss.dto.AgendaSlotDTO;

import java.time.LocalDateTime;
import java.util.List;

public interface AgendaProfissionalService {

    List<AgendaSlotDTO> listarSlotsLivres(Long idProfissional, LocalDateTime dia);
}
