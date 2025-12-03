
package com.example.sghss.service;

import com.example.sghss.entity.Notificacao;

public interface NotificacaoService {

    Notificacao notificarPaciente(Long idPaciente, String canal, String mensagem);
}
