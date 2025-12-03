package com.example.sghss.dto;

import lombok.Data;

@Data
public class TeleconsultaCreateDTO {

    private Long idPaciente;
    private Long idProfissional;
    private String motivo;
    
    
	public Long getIdPaciente() {
		return idPaciente;
	}
	public void setIdPaciente(Long idPaciente) {
		this.idPaciente = idPaciente;
	}
	public Long getIdProfissional() {
		return idProfissional;
	}
	public void setIdProfissional(Long idProfissional) {
		this.idProfissional = idProfissional;
	}
	public String getMotivo() {
		return motivo;
	}
	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}
    
    
}
