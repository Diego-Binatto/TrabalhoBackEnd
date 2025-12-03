package com.example.sghss.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "internacao")
@Data
public class Internacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idInternacao;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_paciente")
    private Paciente paciente;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_leito")
    private Leito leito;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_profissional")
    private ProfissionalSaude profissional;

    @Column(nullable = false)
    private LocalDateTime entrada;

    private LocalDateTime alta;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String motivo;

    
	public Long getIdInternacao() {
		return idInternacao;
	}

	public void setIdInternacao(Long idInternacao) {
		this.idInternacao = idInternacao;
	}

	public Paciente getPaciente() {
		return paciente;
	}

	public void setPaciente(Paciente paciente) {
		this.paciente = paciente;
	}

	public Leito getLeito() {
		return leito;
	}

	public void setLeito(Leito leito) {
		this.leito = leito;
	}

	public ProfissionalSaude getProfissional() {
		return profissional;
	}

	public void setProfissional(ProfissionalSaude profissional) {
		this.profissional = profissional;
	}

	public LocalDateTime getEntrada() {
		return entrada;
	}

	public void setEntrada(LocalDateTime entrada) {
		this.entrada = entrada;
	}

	public LocalDateTime getAlta() {
		return alta;
	}

	public void setAlta(LocalDateTime alta) {
		this.alta = alta;
	}

	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}
    
    
}
