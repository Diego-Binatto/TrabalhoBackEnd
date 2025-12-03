package com.example.sghss.controller;

import com.example.sghss.dto.ExameRequestDTO;
import com.example.sghss.dto.ExameResponseDTO;
import com.example.sghss.service.ExameService;
import com.example.sghss.security.PacienteAccessValidator;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exames")
public class ExameController {

    private final ExameService service;
    private final PacienteAccessValidator pacienteValidator;

    public ExameController(ExameService service, PacienteAccessValidator pacienteValidator) {
        this.service = service;
        this.pacienteValidator = pacienteValidator;
    }

    @PostMapping
    public ResponseEntity<ExameResponseDTO> solicitar(@RequestBody ExameRequestDTO dto) {
        pacienteValidator.validarAcessoAoPaciente(dto.getIdPaciente());
        return ResponseEntity.status(201).body(service.solicitar(dto));
    }

    @PutMapping("/{id}/laudo")
    public ResponseEntity<ExameResponseDTO> laudo(@PathVariable Long id,
                                                  @RequestBody String laudo) {
        return ResponseEntity.ok(service.registrarLaudo(id, laudo));
    }

    @PutMapping("/{id}/cancelar")
    public ResponseEntity<ExameResponseDTO> cancelar(@PathVariable Long id) {
        pacienteValidator.validarExameDoPaciente(id);
        return ResponseEntity.ok(service.cancelar(id));
    }

    @GetMapping("/paciente/{idPaciente}")
    public ResponseEntity<List<ExameResponseDTO>> listarPorPaciente(@PathVariable Long idPaciente) {
        pacienteValidator.validarAcessoAoPaciente(idPaciente);
        return ResponseEntity.ok(service.listarPorPaciente(idPaciente));
    }
}
