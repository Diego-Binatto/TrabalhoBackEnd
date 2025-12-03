package com.example.sghss.controller;

import com.example.sghss.entity.ReceitaDigital;
import lombok.Data;
import com.example.sghss.security.PacienteAccessValidator;
import com.example.sghss.service.ReceitaDigitalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/receitas")
public class ReceitaDigitalController {

    private final ReceitaDigitalService service;
    private final PacienteAccessValidator pacienteValidator;

    public ReceitaDigitalController(ReceitaDigitalService service, PacienteAccessValidator pacienteValidator) {
        this.service = service;
        this.pacienteValidator = pacienteValidator;
    }

    @PostMapping("/emitir")
    public ResponseEntity<ReceitaDigital> emitir(@RequestBody ReceitaEmitirRequest dto) {
        ReceitaDigital r = service.emitir(dto.getIdPaciente(), dto.getIdProfissional(), dto.getMedicacao(), dto.getDosagem());
        return ResponseEntity.status(201).body(r);
    }

    @GetMapping("/validar/{token}")
    public ResponseEntity<ReceitaDigital> validar(@PathVariable String token) {
        return ResponseEntity.ok(service.buscarPorToken(token));
    }

    @GetMapping("/paciente/{idPaciente}")
    public ResponseEntity<List<ReceitaDigital>> listarPorPaciente(@PathVariable Long idPaciente) {
        pacienteValidator.validarAcessoAoPaciente(idPaciente);
        return ResponseEntity.ok(service.listarPorPaciente(idPaciente));
    }

    @Data
    public static class ReceitaEmitirRequest {
        private Long idPaciente;
        private Long idProfissional;
        private String medicacao;
        private String dosagem;
    }
}
