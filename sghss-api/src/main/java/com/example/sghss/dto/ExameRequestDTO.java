package com.example.sghss.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ExameRequestDTO {

    private Long idPaciente;
    private String tipo;
    private LocalDateTime dataHora;
	public Long getIdPaciente() {
		return idPaciente;
	}
	public void setIdPaciente(Long idPaciente) {
		this.idPaciente = idPaciente;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public LocalDateTime getDataHora() {
		return dataHora;
	}
	public void setDataHora(LocalDateTime dataHora) {
		this.dataHora = dataHora;
	}
    
    
}
