package com.example.sghss.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "teleconsulta")
@Data
public class Teleconsulta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTeleconsulta;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_paciente")
    private Paciente paciente;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_profissional")
    private ProfissionalSaude profissional;

    private LocalDateTime inicio;
    private LocalDateTime fim;
    private Long duracaoMinutos;

    @Enumerated(EnumType.STRING)
    private StatusTeleconsulta status = StatusTeleconsulta.ABERTA;

    private String motivo;

    public enum StatusTeleconsulta {
        ABERTA,
        EM_ANDAMENTO,
        FINALIZADA
    }

	public Long getIdTeleconsulta() {
		return idTeleconsulta;
	}

	public void setIdTeleconsulta(Long idTeleconsulta) {
		this.idTeleconsulta = idTeleconsulta;
	}

	public Paciente getPaciente() {
		return paciente;
	}

	public void setPaciente(Paciente paciente) {
		this.paciente = paciente;
	}

	public ProfissionalSaude getProfissional() {
		return profissional;
	}

	public void setProfissional(ProfissionalSaude profissional) {
		this.profissional = profissional;
	}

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

	public Long getDuracaoMinutos() {
		return duracaoMinutos;
	}

	public void setDuracaoMinutos(Long duracaoMinutos) {
		this.duracaoMinutos = duracaoMinutos;
	}

	public StatusTeleconsulta getStatus() {
		return status;
	}

	public void setStatus(StatusTeleconsulta status) {
		this.status = status;
	}

	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}
    
    
}
