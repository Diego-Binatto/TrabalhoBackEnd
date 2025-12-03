package com.example.sghss.controller;

import com.example.sghss.entity.ProfissionalSaude;
import com.example.sghss.service.ProfissionalSaudeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profissionais")
public class ProfissionalSaudeController {

    private final ProfissionalSaudeService service;

    public ProfissionalSaudeController(ProfissionalSaudeService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ProfissionalSaude> criar(@RequestBody ProfissionalSaude profissional) {
        return ResponseEntity.status(201).body(service.criar(profissional));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProfissionalSaude> atualizar(@PathVariable Long id,
                                                       @RequestBody ProfissionalSaude profissional) {
        return ResponseEntity.ok(service.atualizar(id, profissional));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProfissionalSaude> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscar(id));
    }

    @GetMapping
    public ResponseEntity<List<ProfissionalSaude>> listar() {
        return ResponseEntity.ok(service.listar());
    }
}
