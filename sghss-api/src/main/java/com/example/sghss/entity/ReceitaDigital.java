package com.example.sghss.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "receita_digital")
@Data
public class ReceitaDigital {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idReceita;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_paciente")
    private Paciente paciente;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_profissional")
    private ProfissionalSaude profissional;

    @Column(nullable = false)
    private String medicacao;

    @Column(nullable = false)
    private String dosagem;

    @Column(nullable = false)
    private LocalDateTime dataEmissao;

    @Column(nullable = false, unique = true)
    private String tokenValidacao;

    @Column(nullable = false)
    private String urlValidacao;

    private String pdfPath;

	public Long getIdReceita() {
		return idReceita;
	}

	public void setIdReceita(Long idReceita) {
		this.idReceita = idReceita;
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

	public String getMedicacao() {
		return medicacao;
	}

	public void setMedicacao(String medicacao) {
		this.medicacao = medicacao;
	}

	public String getDosagem() {
		return dosagem;
	}

	public void setDosagem(String dosagem) {
		this.dosagem = dosagem;
	}

	public LocalDateTime getDataEmissao() {
		return dataEmissao;
	}

	public void setDataEmissao(LocalDateTime dataEmissao) {
		this.dataEmissao = dataEmissao;
	}

	public String getTokenValidacao() {
		return tokenValidacao;
	}

	public void setTokenValidacao(String tokenValidacao) {
		this.tokenValidacao = tokenValidacao;
	}

	public String getUrlValidacao() {
		return urlValidacao;
	}

	public void setUrlValidacao(String urlValidacao) {
		this.urlValidacao = urlValidacao;
	}

	public String getPdfPath() {
		return pdfPath;
	}

	public void setPdfPath(String pdfPath) {
		this.pdfPath = pdfPath;
	}
    
    
}
