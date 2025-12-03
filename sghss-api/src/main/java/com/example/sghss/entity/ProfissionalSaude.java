package com.example.sghss.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "profissional_saude")
@Data
public class ProfissionalSaude {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idProfissional;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String especialidade;

    
	public Long getIdProfissional() {
		return idProfissional;
	}

	public void setIdProfissional(Long idProfissional) {
		this.idProfissional = idProfissional;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEspecialidade() {
		return especialidade;
	}

	public void setEspecialidade(String especialidade) {
		this.especialidade = especialidade;
	}
    
    
}
