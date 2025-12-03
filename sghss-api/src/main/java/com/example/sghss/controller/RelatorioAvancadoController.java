
package com.example.sghss.controller;

import com.example.sghss.dto.RelatorioAdministrativoDTO;
import com.example.sghss.dto.RelatorioFinanceiroDTO;
import com.example.sghss.service.RelatorioAdministrativoService;
import com.example.sghss.service.RelatorioFinanceiroService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/relatorios/avancados")
public class RelatorioAvancadoController {

    private final RelatorioFinanceiroService financeiroService;
    private final RelatorioAdministrativoService administrativoService;

    public RelatorioAvancadoController(RelatorioFinanceiroService financeiroService,
                                       RelatorioAdministrativoService administrativoService) {
        this.financeiroService = financeiroService;
        this.administrativoService = administrativoService;
    }

    @GetMapping("/financeiro")
    public ResponseEntity<RelatorioFinanceiroDTO> financeiro(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fim) {
        return ResponseEntity.ok(financeiroService.gerar(inicio, fim));
    }

    @GetMapping("/administrativo")
    public ResponseEntity<RelatorioAdministrativoDTO> administrativo() {
        return ResponseEntity.ok(administrativoService.gerar());
    }
}
