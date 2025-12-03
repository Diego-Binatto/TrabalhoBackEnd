
package com.example.sghss.service.impl;

import com.example.sghss.entity.Notificacao;
import com.example.sghss.entity.Paciente;
import com.example.sghss.repository.NotificacaoRepository;
import com.example.sghss.repository.PacienteRepository;
import com.example.sghss.service.NotificacaoService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class NotificacaoServiceImpl implements NotificacaoService {

    private final NotificacaoRepository notificacaoRepo;
    private final PacienteRepository pacienteRepo;

    public NotificacaoServiceImpl(NotificacaoRepository notificacaoRepo,
                                  PacienteRepository pacienteRepo) {
        this.notificacaoRepo = notificacaoRepo;
        this.pacienteRepo = pacienteRepo;
    }

    @Override
    public Notificacao notificarPaciente(Long idPaciente, String canal, String mensagem) {

        Paciente paciente = pacienteRepo.findById(idPaciente)
                .orElseThrow(() -> new EntityNotFoundException("Paciente não encontrado"));

        Notificacao n = new Notificacao();
        n.setPaciente(paciente);
        n.setCanal(canal);
        n.setMensagem(mensagem);
        n.setDataEnvio(LocalDateTime.now());
        n.setStatus(Notificacao.StatusNotificacao.ENVIADA);

        // Aqui seria o ponto para integrar com email/SMS/Push de verdade
        return notificacaoRepo.save(n);
    }
}
