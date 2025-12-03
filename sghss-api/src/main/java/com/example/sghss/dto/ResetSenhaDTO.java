package com.example.sghss.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ResetSenhaDTO {

    @NotBlank
    private String novaSenha;

    
	public String getNovaSenha() {
		return novaSenha;
	}

	public void setNovaSenha(String novaSenha) {
		this.novaSenha = novaSenha;
	}
    
    
}
