package com.example.sghss.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AgendaSlotDTO {

    private LocalDateTime inicio;
    private LocalDateTime fim;
    private boolean ocupado;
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
	public boolean isOcupado() {
		return ocupado;
	}
	public void setOcupado(boolean ocupado) {
		this.ocupado = ocupado;
	}
    
    
}
