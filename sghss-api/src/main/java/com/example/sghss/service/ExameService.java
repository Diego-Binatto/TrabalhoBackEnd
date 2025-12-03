package com.example.sghss.service;

import com.example.sghss.dto.ExameRequestDTO;
import com.example.sghss.dto.ExameResponseDTO;

import java.util.List;

public interface ExameService {

    ExameResponseDTO solicitar(ExameRequestDTO dto);
    ExameResponseDTO registrarLaudo(Long idExame, String laudo);
    ExameResponseDTO cancelar(Long idExame);
    List<ExameResponseDTO> listarPorPaciente(Long idPaciente);
}
