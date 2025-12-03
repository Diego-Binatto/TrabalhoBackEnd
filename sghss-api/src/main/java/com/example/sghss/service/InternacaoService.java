
package com.example.sghss.service;

import com.example.sghss.entity.Internacao;
import java.util.List;

public interface InternacaoService {

    Internacao internar(Long idPaciente, Long idLeito, Long idProfissional, String motivo);

    Internacao alta(Long idInternacao, String resumoAlta);

    List<Internacao> listarAtivas();

    List<Internacao> listarPorPaciente(Long idPaciente);
}
