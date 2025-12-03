package com.example.sghss.controller;

import com.example.sghss.entity.BackupInfo;
import com.example.sghss.repository.BackupInfoRepository;
import com.example.sghss.service.BackupService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/backups")
public class BackupController {

    private final BackupService backupService;
    private final BackupInfoRepository repo;

    public BackupController(BackupService backupService, BackupInfoRepository repo) {
        this.backupService = backupService;
        this.repo = repo;
    }

    @PostMapping("/gerar")
    public ResponseEntity<BackupInfo> gerar() throws Exception {
        return ResponseEntity.status(201).body(backupService.gerarBackupFake());
    }

    @GetMapping
    public ResponseEntity<List<BackupInfo>> listar() {
        return ResponseEntity.ok(repo.findAll());
    }

    @GetMapping("/{id}/download")
    public ResponseEntity<byte[]> download(@PathVariable Long id) throws Exception {
        BackupInfo info = repo.findById(id).orElseThrow();
        byte[] bytes = Files.readAllBytes(Path.of(info.getNomeArquivo()));

        return ResponseEntity.ok()
                .header("Content-Type", "application/zip")
                .header("Content-Disposition", "attachment; filename=\"backup.zip\"")
                .body(bytes);

    }

    @GetMapping("/{id}/integridade")
    public ResponseEntity<Map<String, Object>> integridade(@PathVariable Long id) throws Exception {
        BackupInfo info = repo.findById(id).orElseThrow();
        String hashAtual = backupService.calcularHashAtual(info.getNomeArquivo());

        boolean integro = hashAtual.equals(info.getHashGlobal());

        return ResponseEntity.ok(Map.of(
                "idBackup", info.getIdBackup(),
                "hashRegistrado", info.getHashGlobal(),
                "hashAtual", hashAtual,
                "integro", integro
        ));
    }
}
