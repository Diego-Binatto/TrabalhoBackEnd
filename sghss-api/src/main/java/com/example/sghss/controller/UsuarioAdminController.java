package com.example.sghss.controller;

import com.example.sghss.dto.ResetSenhaDTO;
import com.example.sghss.dto.UsuarioAdminResponseDTO;
import com.example.sghss.service.UsuarioAdminService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/usuarios")
public class UsuarioAdminController {

    private final UsuarioAdminService service;

    public UsuarioAdminController(UsuarioAdminService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<UsuarioAdminResponseDTO>> listar() {
        return ResponseEntity.ok(service.listarUsuarios());
    }

    @PutMapping("/{id}/bloquear")
    public ResponseEntity<UsuarioAdminResponseDTO> bloquear(@PathVariable Long id) {
        return ResponseEntity.ok(service.bloquear(id));
    }

    @PutMapping("/{id}/desbloquear")
    public ResponseEntity<UsuarioAdminResponseDTO> desbloquear(@PathVariable Long id) {
        return ResponseEntity.ok(service.desbloquear(id));
    }

    @PutMapping("/{id}/redefinir-senha")
    public ResponseEntity<UsuarioAdminResponseDTO> redefinirSenha(@PathVariable Long id,
                                                                  @Valid @RequestBody ResetSenhaDTO dto) {
        return ResponseEntity.ok(service.redefinirSenha(id, dto));
    }
}
