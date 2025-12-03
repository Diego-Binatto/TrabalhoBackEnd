
package com.example.sghss.controller;

import com.example.sghss.entity.Prontuario;
import com.example.sghss.service.ProntuarioService;
import com.example.sghss.security.PacienteAccessValidator;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prontuarios")
public class ProntuarioController {

    private final ProntuarioService service;
    private final PacienteAccessValidator pacienteValidator;

    public ProntuarioController(ProntuarioService service, PacienteAccessValidator pacienteValidator) {
        this.service = service;
        this.pacienteValidator = pacienteValidator;
    }

    @PostMapping("/anotacao")
    public ResponseEntity<Prontuario> adicionar(
            @RequestParam Long idPaciente,
            @RequestParam Long idProfissional,
            @RequestParam String titulo,
            @RequestParam String anotacao
    ) {
        return ResponseEntity.status(201)
                .body(service.adicionarAnotacaoManual(idPaciente, idProfissional, titulo, anotacao));
    }

    @GetMapping("/paciente/{idPaciente}")
    public ResponseEntity<List<Prontuario>> listarPorPaciente(@PathVariable Long idPaciente) {
        pacienteValidator.validarAcessoAoPaciente(idPaciente);
        return ResponseEntity.ok(service.listarPorPaciente(idPaciente));
    }
}
