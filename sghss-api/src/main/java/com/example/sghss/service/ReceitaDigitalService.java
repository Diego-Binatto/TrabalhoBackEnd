package com.example.sghss.service;

import com.example.sghss.entity.ReceitaDigital;
import java.util.List;

public interface ReceitaDigitalService {

    ReceitaDigital emitir(Long idPaciente, Long idProfissional, String medicacao, String dosagem);

    ReceitaDigital buscarPorToken(String token);

    List<ReceitaDigital> listarPorPaciente(Long idPaciente);
}
