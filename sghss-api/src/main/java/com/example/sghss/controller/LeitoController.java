
package com.example.sghss.controller;

import com.example.sghss.entity.Leito;
import com.example.sghss.service.LeitoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leitos")
public class LeitoController {

    private final LeitoService service;

    public LeitoController(LeitoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Leito> cadastrar(@RequestBody Leito l) {
        return ResponseEntity.status(201).body(service.cadastrar(l));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Leito> atualizar(@PathVariable Long id, @RequestBody Leito l) {
        return ResponseEntity.ok(service.atualizar(id, l));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<Leito>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Leito>> listarPorStatus(@PathVariable Leito.StatusLeito status) {
        return ResponseEntity.ok(service.listarPorStatus(status));
    }

    @PutMapping("/{id}/status/{status}")
    public ResponseEntity<Leito> atualizarStatus(
            @PathVariable Long id,
            @PathVariable Leito.StatusLeito status) {
        return ResponseEntity.ok(service.atualizarStatus(id, status));
    }
}
