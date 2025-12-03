package com.example.sghss.service;

import com.example.sghss.dto.FiltroDataDTO;
import com.example.sghss.dto.RelatorioClinicoDTO;

public interface RelatorioClinicoService {

    RelatorioClinicoDTO gerar(FiltroDataDTO filtro);
}
