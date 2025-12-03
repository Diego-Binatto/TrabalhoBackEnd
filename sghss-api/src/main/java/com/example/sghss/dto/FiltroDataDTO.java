package com.example.sghss.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class FiltroDataDTO {

    private LocalDate inicio;
    private LocalDate fim;
    
	public LocalDate getInicio() {
		return inicio;
	}
	public void setInicio(LocalDate inicio) {
		this.inicio = inicio;
	}
	public LocalDate getFim() {
		return fim;
	}
	public void setFim(LocalDate fim) {
		this.fim = fim;
	}
    
    
}
