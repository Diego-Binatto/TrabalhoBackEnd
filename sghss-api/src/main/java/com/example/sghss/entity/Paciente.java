package com.example.sghss.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

import com.example.sghss.config.CriptografiaAesConverter;
import com.example.sghss.entity.Usuario;

@Entity
@Table(name = "paciente")
@Data
public class Paciente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPaciente;

    private String nome;
    private LocalDate dataNascimento;
    @Convert(converter = CriptografiaAesConverter.class)
    private String cpf;
    @Convert(converter = CriptografiaAesConverter.class)
    private String endereco;
    @Convert(converter = CriptografiaAesConverter.class)
    private String telefone;
    @Convert(converter = CriptografiaAesConverter.class)
    private String email;

    @OneToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoPaciente estado = EstadoPaciente.EM_TRIAGEM;

    public enum EstadoPaciente {
        EM_TRIAGEM,
        INTERNADO,
        ALTA
    }

	public Long getIdPaciente() {
		return idPaciente;
	}

	public void setIdPaciente(Long idPaciente) {
		this.idPaciente = idPaciente;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public LocalDate getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(LocalDate dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public EstadoPaciente getEstado() {
		return estado;
	}

	public void setEstado(EstadoPaciente estado) {
		this.estado = estado;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}
}
