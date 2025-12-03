package com.example.sghss.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ExameResponseDTO {

    private Long idExame;
    private Long idPaciente;
    private String nomePaciente;
    private String tipo;
    private String laudo;
    private LocalDateTime dataHora;
    private String status;
	public Long getIdExame() {
		return idExame;
	}
	public void setIdExame(Long idExame) {
		this.idExame = idExame;
	}
	public Long getIdPaciente() {
		return idPaciente;
	}
	public void setIdPaciente(Long idPaciente) {
		this.idPaciente = idPaciente;
	}
	public String getNomePaciente() {
		return nomePaciente;
	}
	public void setNomePaciente(String nomePaciente) {
		this.nomePaciente = nomePaciente;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public String getLaudo() {
		return laudo;
	}
	public void setLaudo(String laudo) {
		this.laudo = laudo;
	}
	public LocalDateTime getDataHora() {
		return dataHora;
	}
	public void setDataHora(LocalDateTime dataHora) {
		this.dataHora = dataHora;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
    
    
}
