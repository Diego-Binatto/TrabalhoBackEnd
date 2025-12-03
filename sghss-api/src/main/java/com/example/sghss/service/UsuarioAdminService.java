package com.example.sghss.service;

import com.example.sghss.dto.ResetSenhaDTO;
import com.example.sghss.dto.UsuarioAdminResponseDTO;

import java.util.List;

public interface UsuarioAdminService {

    List<UsuarioAdminResponseDTO> listarUsuarios();
    UsuarioAdminResponseDTO bloquear(Long idUsuario);
    UsuarioAdminResponseDTO desbloquear(Long idUsuario);
    UsuarioAdminResponseDTO redefinirSenha(Long idUsuario, ResetSenhaDTO dto);
}
