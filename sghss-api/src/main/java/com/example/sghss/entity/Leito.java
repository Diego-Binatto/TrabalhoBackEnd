package com.example.sghss.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "leito")
@Data
public class Leito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idLeito;

    @Column(nullable = false)
    private String numero;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusLeito status = StatusLeito.DISPONIVEL;

    @Column
    private String descricao;
    
    public enum StatusLeito {
        DISPONIVEL,
        OCUPADO,
        MANUTENCAO
    }

    
    
	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Long getIdLeito() {
		return idLeito;
	}

	public void setIdLeito(Long idLeito) {
		this.idLeito = idLeito;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public StatusLeito getStatus() {
		return status;
	}

	public void setStatus(StatusLeito status) {
		this.status = status;
	}
    
}
