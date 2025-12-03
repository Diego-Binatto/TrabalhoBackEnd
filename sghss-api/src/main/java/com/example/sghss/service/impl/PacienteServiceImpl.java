package com.example.sghss.service.impl;

import com.example.sghss.entity.Paciente;
import com.example.sghss.entity.Usuario;
import com.example.sghss.repository.PacienteRepository;
import com.example.sghss.repository.UsuarioRepository;
import com.example.sghss.service.PacienteService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteServiceImpl implements PacienteService {

    private final PacienteRepository pacienteRepository;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public PacienteServiceImpl(PacienteRepository pacienteRepository,
                               UsuarioRepository usuarioRepository,
                               PasswordEncoder passwordEncoder) {
        this.pacienteRepository = pacienteRepository;
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Paciente cadastrar(Paciente paciente) {
        if (pacienteRepository.existsByCpf(paciente.getCpf())) {
            throw new RuntimeException("CPF ja cadastrado");
        }

        // Garante que cada paciente tenha um usuario vinculado com role PACIENTE.
        if (paciente.getUsuario() == null) {
            String username = gerarUsername(paciente);
            String senhaEmTexto = gerarSenhaInicial(paciente);

            if (usuarioRepository.findByUsername(username) != null) {
                throw new RuntimeException("Username ja utilizado: " + username);
            }

            Usuario novoUsuario = new Usuario();
            novoUsuario.setUsername(username);
            novoUsuario.setSenha(passwordEncoder.encode(senhaEmTexto));
            novoUsuario.setRole(Usuario.Role.PACIENTE);
            novoUsuario.setAtivo(true);

            usuarioRepository.save(novoUsuario);
            paciente.setUsuario(novoUsuario);
        }

        return pacienteRepository.save(paciente);
    }

    @Override
    public Paciente buscarPorId(Long id) {
        return pacienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paciente nao encontrado"));
    }

    @Override
    public List<Paciente> listarTodos() {
        return pacienteRepository.findAll();
    }

    private String gerarUsername(Paciente paciente) {
        if (paciente.getEmail() != null && !paciente.getEmail().isBlank()) {
            return paciente.getEmail();
        }
        if (paciente.getCpf() != null && !paciente.getCpf().isBlank()) {
            return paciente.getCpf().replaceAll("\\D", "");
        }
        return "paciente_" + System.currentTimeMillis();
    }

    private String gerarSenhaInicial(Paciente paciente) {
        if (paciente.getCpf() != null) {
            String numeros = paciente.getCpf().replaceAll("\\D", "");
            if (numeros.length() >= 4) {
                return "paciente-" + numeros.substring(numeros.length() - 4);
            }
        }
        return "paciente123";
    }
}
