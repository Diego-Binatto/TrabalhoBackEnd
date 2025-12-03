
package com.example.sghss.service;

import com.example.sghss.entity.Prontuario;

import java.util.List;

public interface ProntuarioService {

    Prontuario adicionarAnotacaoManual(Long idPaciente, Long idProfissional, String titulo, String anotacao);

    List<Prontuario> listarPorPaciente(Long idPaciente);
}
