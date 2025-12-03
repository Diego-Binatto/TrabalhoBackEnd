
package com.example.sghss.service;

import com.example.sghss.dto.RelatorioFinanceiroDTO;

import java.time.LocalDate;

public interface RelatorioFinanceiroService {

    RelatorioFinanceiroDTO gerar(LocalDate inicio, LocalDate fim);
}
