package com.example.sghss.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TeleconsultaResponseDTO {

    private Long idTeleconsulta;
    private String profissional;
    private String paciente;
    private String status;
    private LocalDateTime inicio;
    private LocalDateTime fim;
    private Long duracaoMinutos;
    private String motivo;
    
	public Long getIdTeleconsulta() {
		return idTeleconsulta;
	}
	public void setIdTeleconsulta(Long idTeleconsulta) {
		this.idTeleconsulta = idTeleconsulta;
	}
	public String getProfissional() {
		return profissional;
	}
	public void setProfissional(String profissional) {
		this.profissional = profissional;
	}
	public String getPaciente() {
		return paciente;
	}
	public void setPaciente(String paciente) {
		this.paciente = paciente;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public LocalDateTime getInicio() {
		return inicio;
	}
	public void setInicio(LocalDateTime inicio) {
		this.inicio = inicio;
	}
	public LocalDateTime getFim() {
		return fim;
	}
	public void setFim(LocalDateTime fim) {
		this.fim = fim;
	}
	public Long getDuracaoMinutos() {
		return duracaoMinutos;
	}
	public void setDuracaoMinutos(Long duracaoMinutos) {
		this.duracaoMinutos = duracaoMinutos;
	}
	public String getMotivo() {
		return motivo;
	}
	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}
    
    
}
