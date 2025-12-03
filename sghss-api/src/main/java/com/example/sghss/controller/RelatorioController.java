package com.example.sghss.controller;

import com.example.sghss.dto.FiltroDataDTO;
import com.example.sghss.dto.RelatorioClinicoDTO;
import com.example.sghss.service.RelatorioClinicoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/relatorios")
public class RelatorioController {

    private final RelatorioClinicoService clinicoService;

    public RelatorioController(RelatorioClinicoService clinicoService) {
        this.clinicoService = clinicoService;
    }

    @PostMapping("/clinico")
    public ResponseEntity<RelatorioClinicoDTO> clinico(@RequestBody FiltroDataDTO filtro) {
        return ResponseEntity.ok(clinicoService.gerar(filtro));
    }
}
