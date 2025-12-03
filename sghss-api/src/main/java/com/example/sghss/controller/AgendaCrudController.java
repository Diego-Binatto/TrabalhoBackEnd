
package com.example.sghss.controller;

import com.example.sghss.entity.AgendaProfissional;
import com.example.sghss.service.AgendaCrudService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/agendas/crud")
public class AgendaCrudController {

    private final AgendaCrudService service;

    public AgendaCrudController(AgendaCrudService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<AgendaProfissional> criar(@RequestBody AgendaProfissional agenda) {
        return ResponseEntity.status(201).body(service.criar(agenda));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AgendaProfissional> atualizar(
            @PathVariable Long id,
            @RequestBody AgendaProfissional agenda) {
        return ResponseEntity.ok(service.atualizar(id, agenda));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AgendaProfissional> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscar(id));
    }

    @GetMapping("/profissional/{idProf}")
    public ResponseEntity<List<AgendaProfissional>> listarPorProfissional(@PathVariable Long idProf) {
        return ResponseEntity.ok(service.listarPorProfissional(idProf));
    }
}
