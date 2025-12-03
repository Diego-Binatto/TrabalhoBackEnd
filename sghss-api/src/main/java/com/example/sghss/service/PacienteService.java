package com.example.sghss.service;

import com.example.sghss.entity.Paciente;
import java.util.List;

public interface PacienteService {

    Paciente cadastrar(Paciente paciente);

    Paciente buscarPorId(Long id);

    List<Paciente> listarTodos();
}
