package com.example.sghss.service;

import com.example.sghss.dto.ConsultaRequestDTO;
import com.example.sghss.dto.ConsultaResponseDTO;

import java.util.List;

public interface ConsultaService {

    ConsultaResponseDTO agendar(ConsultaRequestDTO dto);
    ConsultaResponseDTO confirmar(Long idConsulta);
    ConsultaResponseDTO cancelar(Long idConsulta);
    List<ConsultaResponseDTO> listarPorPaciente(Long idPaciente);
}
