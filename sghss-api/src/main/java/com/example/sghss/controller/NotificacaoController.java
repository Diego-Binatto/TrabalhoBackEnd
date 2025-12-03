
package com.example.sghss.controller;

import com.example.sghss.entity.Notificacao;
import com.example.sghss.service.NotificacaoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notificacoes")
public class NotificacaoController {

    private final NotificacaoService service;

    public NotificacaoController(NotificacaoService service) {
        this.service = service;
    }

    @PostMapping("/enviar")
    public ResponseEntity<Notificacao> enviar(
            @RequestParam Long idPaciente,
            @RequestParam String canal,
            @RequestParam String mensagem
    ) {
        return ResponseEntity.status(201)
                .body(service.notificarPaciente(idPaciente, canal, mensagem));
    }
}
