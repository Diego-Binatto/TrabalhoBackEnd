package com.example.sghss.service;

import com.example.sghss.entity.BackupInfo;
import com.example.sghss.repository.BackupInfoRepository;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class BackupService {

    private final HashService hashService;
    private final BackupInfoRepository repo;

    private final Path raizBackup = Paths.get("backups");

    public BackupService(HashService hashService, BackupInfoRepository repo) {
        this.hashService = hashService;
        this.repo = repo;
    }

    public BackupInfo gerarBackupFake() throws Exception {
        if (!Files.exists(raizBackup)) {
            Files.createDirectories(raizBackup);
        }

        String nome = "backup_" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) + ".zip";
        Path destino = raizBackup.resolve(nome);

        Files.writeString(destino, "backup placeholder");

        String hash = hashService.sha256(destino);

        BackupInfo info = new BackupInfo();
        info.setNomeArquivo(destino.toString());
        info.setDataGeracao(LocalDateTime.now());
        info.setHashGlobal(hash);
        info.setTamanhoBytes(Files.size(destino));
        info.setObservacao("Backup placeholder - ajuste para usar mysqldump e zip real");
        repo.save(info);

        return info;
    }

    public String calcularHashAtual(String caminho) throws Exception {
        return hashService.sha256(Path.of(caminho));
    }
}
