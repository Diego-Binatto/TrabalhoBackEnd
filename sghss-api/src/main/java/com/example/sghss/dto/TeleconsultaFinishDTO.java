package com.example.sghss.dto;

import lombok.Data;

@Data
public class TeleconsultaFinishDTO {

    private String resumo;

	public String getResumo() {
		return resumo;
	}

	public void setResumo(String resumo) {
		this.resumo = resumo;
	}
    
    
}
