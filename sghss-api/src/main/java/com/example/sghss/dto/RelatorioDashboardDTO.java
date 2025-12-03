package com.example.sghss.dto;

import lombok.Data;

@Data
public class RelatorioDashboardDTO {

    private long pacientes;
    private long profissionais;
    private long consultasHoje;
    private long examesHoje;
    private long internacoesAtivas;
    private long leitosDisponiveis;
    
	public long getPacientes() {
		return pacientes;
	}
	public void setPacientes(long pacientes) {
		this.pacientes = pacientes;
	}
	public long getProfissionais() {
		return profissionais;
	}
	public void setProfissionais(long profissionais) {
		this.profissionais = profissionais;
	}
	public long getConsultasHoje() {
		return consultasHoje;
	}
	public void setConsultasHoje(long consultasHoje) {
		this.consultasHoje = consultasHoje;
	}
	public long getExamesHoje() {
		return examesHoje;
	}
	public void setExamesHoje(long examesHoje) {
		this.examesHoje = examesHoje;
	}
	public long getInternacoesAtivas() {
		return internacoesAtivas;
	}
	public void setInternacoesAtivas(long internacoesAtivas) {
		this.internacoesAtivas = internacoesAtivas;
	}
	public long getLeitosDisponiveis() {
		return leitosDisponiveis;
	}
	public void setLeitosDisponiveis(long leitosDisponiveis) {
		this.leitosDisponiveis = leitosDisponiveis;
	}
    
    
}
