package com.example.sghss.service.impl;

import com.example.sghss.dto.ResetSenhaDTO;
import com.example.sghss.dto.UsuarioAdminResponseDTO;
import com.example.sghss.entity.Usuario;
import com.example.sghss.repository.UsuarioRepository;
import com.example.sghss.service.UsuarioAdminService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioAdminServiceImpl implements UsuarioAdminService {

    private final UsuarioRepository usuarioRepo;
    private final PasswordEncoder passwordEncoder;

    public UsuarioAdminServiceImpl(UsuarioRepository usuarioRepo, PasswordEncoder passwordEncoder) {
        this.usuarioRepo = usuarioRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional(readOnly = true)
    public List<UsuarioAdminResponseDTO> listarUsuarios() {
        return usuarioRepo.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public UsuarioAdminResponseDTO bloquear(Long idUsuario) {
        Usuario u = usuarioRepo.findById(idUsuario)
                .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado"));
        u.setAtivo(false);
        usuarioRepo.save(u);
        return toDTO(u);
    }

    @Override
    @Transactional
    public UsuarioAdminResponseDTO desbloquear(Long idUsuario) {
        Usuario u = usuarioRepo.findById(idUsuario)
                .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado"));
        u.setAtivo(true);
        usuarioRepo.save(u);
        return toDTO(u);
    }

    @Override
    @Transactional
    public UsuarioAdminResponseDTO redefinirSenha(Long idUsuario, ResetSenhaDTO dto) {
        Usuario u = usuarioRepo.findById(idUsuario)
                .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado"));
        u.setSenha(passwordEncoder.encode(dto.getNovaSenha()));
        usuarioRepo.save(u);
        return toDTO(u);
    }

    private UsuarioAdminResponseDTO toDTO(Usuario u) {
        UsuarioAdminResponseDTO dto = new UsuarioAdminResponseDTO();
        dto.setId(u.getIdUsuario());
        dto.setUsername(u.getUsername());
        dto.setRole(u.getRole().name());
        dto.setAtivo(Boolean.TRUE.equals(u.getAtivo()));
        return dto;
    }
}
