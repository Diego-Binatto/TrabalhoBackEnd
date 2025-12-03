
package com.example.sghss.controller;

import com.example.sghss.entity.Internacao;
import com.example.sghss.service.InternacaoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/internacoes")
public class InternacaoController {

    private final InternacaoService service;

    public InternacaoController(InternacaoService service) {
        this.service = service;
    }

    @PostMapping("/internar")
    public ResponseEntity<Internacao> internar(@RequestBody InternacaoRequest dto) {
        return ResponseEntity.status(201).body(
                service.internar(dto.getIdPaciente(), dto.getIdLeito(), dto.getIdProfissional(), dto.getMotivo())
        );
    }

    @PutMapping("/{id}/alta")
    public ResponseEntity<Internacao> alta(@PathVariable Long id, @RequestBody AltaRequest dto) {
        return ResponseEntity.ok(service.alta(id, dto.getResumoAlta()));
    }

    @GetMapping("/ativas")
    public ResponseEntity<List<Internacao>> listarAtivas() {
        return ResponseEntity.ok(service.listarAtivas());
    }

    @GetMapping("/paciente/{idPaciente}")
    public ResponseEntity<List<Internacao>> listarPorPaciente(@PathVariable Long idPaciente) {
        return ResponseEntity.ok(service.listarPorPaciente(idPaciente));
    }

    public static class InternacaoRequest {
        private Long idPaciente;
        private Long idLeito;
        private Long idProfissional;
        private String motivo;

        public Long getIdPaciente() {
            return idPaciente;
        }

        public void setIdPaciente(Long idPaciente) {
            this.idPaciente = idPaciente;
        }

        public Long getIdLeito() {
            return idLeito;
        }

        public void setIdLeito(Long idLeito) {
            this.idLeito = idLeito;
        }

        public Long getIdProfissional() {
            return idProfissional;
        }

        public void setIdProfissional(Long idProfissional) {
            this.idProfissional = idProfissional;
        }

        public String getMotivo() {
            return motivo;
        }

        public void setMotivo(String motivo) {
            this.motivo = motivo;
        }
    }

    public static class AltaRequest {
        private String resumoAlta;

        public String getResumoAlta() {
            return resumoAlta;
        }

        public void setResumoAlta(String resumoAlta) {
            this.resumoAlta = resumoAlta;
        }
    }
}
