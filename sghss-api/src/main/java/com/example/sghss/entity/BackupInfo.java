package com.example.sghss.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "backup_info")
@Data
public class BackupInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idBackup;

    private String nomeArquivo;
    private LocalDateTime dataGeracao;
    private String hashGlobal;
    private Long tamanhoBytes;

    @Column(columnDefinition = "TEXT")
    private String observacao;

	public Long getIdBackup() {
		return idBackup;
	}

	public void setIdBackup(Long idBackup) {
		this.idBackup = idBackup;
	}

	public String getNomeArquivo() {
		return nomeArquivo;
	}

	public void setNomeArquivo(String nomeArquivo) {
		this.nomeArquivo = nomeArquivo;
	}

	public LocalDateTime getDataGeracao() {
		return dataGeracao;
	}

	public void setDataGeracao(LocalDateTime dataGeracao) {
		this.dataGeracao = dataGeracao;
	}

	public String getHashGlobal() {
		return hashGlobal;
	}

	public void setHashGlobal(String hashGlobal) {
		this.hashGlobal = hashGlobal;
	}

	public Long getTamanhoBytes() {
		return tamanhoBytes;
	}

	public void setTamanhoBytes(Long tamanhoBytes) {
		this.tamanhoBytes = tamanhoBytes;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}
}
