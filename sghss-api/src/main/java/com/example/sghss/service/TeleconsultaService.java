package com.example.sghss.service;

import com.example.sghss.dto.TeleconsultaCreateDTO;
import com.example.sghss.dto.TeleconsultaFinishDTO;
import com.example.sghss.dto.TeleconsultaResponseDTO;

public interface TeleconsultaService {

    TeleconsultaResponseDTO iniciar(TeleconsultaCreateDTO dto);
    TeleconsultaResponseDTO finalizar(Long idTeleconsulta, TeleconsultaFinishDTO dto);
}
