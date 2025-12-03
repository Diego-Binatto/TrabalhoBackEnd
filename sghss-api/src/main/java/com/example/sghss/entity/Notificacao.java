package com.example.sghss.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "notificacao")
@Data
public class Notificacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idNotificacao;

    @ManyToOne
    @JoinColumn(name = "id_paciente")
    private Paciente paciente;

    private String canal; // EMAIL, SMS, PUSH
    private String mensagem;

    private LocalDateTime dataEnvio;

    @Enumerated(EnumType.STRING)
    private StatusNotificacao status = StatusNotificacao.PENDENTE;

    public enum StatusNotificacao {
        PENDENTE,
        ENVIADA,
        ERRO
    }

	public Long getIdNotificacao() {
		return idNotificacao;
	}

	public void setIdNotificacao(Long idNotificacao) {
		this.idNotificacao = idNotificacao;
	}

	public Paciente getPaciente() {
		return paciente;
	}

	public void setPaciente(Paciente paciente) {
		this.paciente = paciente;
	}

	public String getCanal() {
		return canal;
	}

	public void setCanal(String canal) {
		this.canal = canal;
	}

	public String getMensagem() {
		return mensagem;
	}

	public void setMensagem(String mensagem) {
		this.mensagem = mensagem;
	}

	public LocalDateTime getDataEnvio() {
		return dataEnvio;
	}

	public void setDataEnvio(LocalDateTime dataEnvio) {
		this.dataEnvio = dataEnvio;
	}

	public StatusNotificacao getStatus() {
		return status;
	}

	public void setStatus(StatusNotificacao status) {
		this.status = status;
	}
    
    
}
