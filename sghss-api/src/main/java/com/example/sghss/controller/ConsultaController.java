package com.example.sghss.controller;

import com.example.sghss.dto.ConsultaRequestDTO;
import com.example.sghss.dto.ConsultaResponseDTO;
import com.example.sghss.service.ConsultaService;
import com.example.sghss.security.PacienteAccessValidator;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/consultas")
public class ConsultaController {

    private final ConsultaService service;
    private final PacienteAccessValidator pacienteValidator;

    public ConsultaController(ConsultaService service, PacienteAccessValidator pacienteValidator) {
        this.service = service;
        this.pacienteValidator = pacienteValidator;
    }

    @PostMapping
    public ResponseEntity<ConsultaResponseDTO> agendar(@RequestBody ConsultaRequestDTO dto) {
        pacienteValidator.validarAcessoAoPaciente(dto.getIdPaciente());
        return ResponseEntity.status(201).body(service.agendar(dto));
    }

    @PutMapping("/{id}/confirmar")
    public ResponseEntity<ConsultaResponseDTO> confirmar(@PathVariable Long id) {
        return ResponseEntity.ok(service.confirmar(id));
    }

    @PutMapping("/{id}/cancelar")
    public ResponseEntity<ConsultaResponseDTO> cancelar(@PathVariable Long id) {
        pacienteValidator.validarConsultaDoPaciente(id);
        return ResponseEntity.ok(service.cancelar(id));
    }

    @GetMapping("/paciente/{idPaciente}")
    public ResponseEntity<List<ConsultaResponseDTO>> listarPorPaciente(@PathVariable Long idPaciente) {
        pacienteValidator.validarAcessoAoPaciente(idPaciente);
        return ResponseEntity.ok(service.listarPorPaciente(idPaciente));
    }
}
