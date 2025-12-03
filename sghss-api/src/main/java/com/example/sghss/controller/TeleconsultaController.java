package com.example.sghss.controller;

import com.example.sghss.dto.TeleconsultaCreateDTO;
import com.example.sghss.dto.TeleconsultaFinishDTO;
import com.example.sghss.dto.TeleconsultaResponseDTO;
import com.example.sghss.service.TeleconsultaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/telemedicina")
public class TeleconsultaController {

    private final TeleconsultaService service;

    public TeleconsultaController(TeleconsultaService service) {
        this.service = service;
    }

    @PostMapping("/iniciar")
    public ResponseEntity<TeleconsultaResponseDTO> iniciar(@RequestBody TeleconsultaCreateDTO dto) {
        return ResponseEntity.status(201).body(service.iniciar(dto));
    }

    @PutMapping("/{id}/finalizar")
    public ResponseEntity<TeleconsultaResponseDTO> finalizar(@PathVariable Long id,
                                                             @RequestBody TeleconsultaFinishDTO dto) {
        return ResponseEntity.ok(service.finalizar(id, dto));
    }
}
