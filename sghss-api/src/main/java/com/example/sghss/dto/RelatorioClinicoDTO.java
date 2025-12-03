package com.example.sghss.dto;

import lombok.Data;

@Data
public class RelatorioClinicoDTO {

    private long totalConsultas;
    private long totalExames;
    private long totalInternacoes;
    private long totalReceitasDigitais;
    private long totalPacientesAtivos;
    
	public long getTotalConsultas() {
		return totalConsultas;
	}
	public void setTotalConsultas(long totalConsultas) {
		this.totalConsultas = totalConsultas;
	}
	public long getTotalExames() {
		return totalExames;
	}
	public void setTotalExames(long totalExames) {
		this.totalExames = totalExames;
	}
	public long getTotalInternacoes() {
		return totalInternacoes;
	}
	public void setTotalInternacoes(long totalInternacoes) {
		this.totalInternacoes = totalInternacoes;
	}
	public long getTotalReceitasDigitais() {
		return totalReceitasDigitais;
	}
	public void setTotalReceitasDigitais(long totalReceitasDigitais) {
		this.totalReceitasDigitais = totalReceitasDigitais;
	}
	public long getTotalPacientesAtivos() {
		return totalPacientesAtivos;
	}
	public void setTotalPacientesAtivos(long totalPacientesAtivos) {
		this.totalPacientesAtivos = totalPacientesAtivos;
	}
    
    
}
