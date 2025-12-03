
package com.example.sghss.controller;

import com.example.sghss.dto.AgendaSlotDTO;
import com.example.sghss.entity.AgendaProfissional;
import com.example.sghss.service.AgendaCrudService;
import com.example.sghss.service.AgendaProfissionalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/agendas")
public class AgendaProfissionalController {

    private final AgendaProfissionalService slotService;
    private final AgendaCrudService crudService;

    public AgendaProfissionalController(AgendaProfissionalService slotService,
                                        AgendaCrudService crudService) {
        this.slotService = slotService;
        this.crudService = crudService;
    }

    @GetMapping("/{idProfissional}/slots")
    public ResponseEntity<List<AgendaSlotDTO>> listarSlots(
            @PathVariable Long idProfissional,
            @RequestParam String data) {

        LocalDateTime dia = LocalDateTime.parse(data);
        return ResponseEntity.ok(slotService.listarSlotsLivres(idProfissional, dia));
    }

    @PostMapping
    public ResponseEntity<AgendaProfissional> criar(@RequestBody AgendaProfissional agenda) {
        return ResponseEntity.status(201).body(crudService.criar(agenda));
    }

    @DeleteMapping("/{idAgenda}")
    public ResponseEntity<Void> deletar(@PathVariable Long idAgenda) {
        crudService.deletar(idAgenda);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/profissional/{idProfissional}")
    public ResponseEntity<List<AgendaProfissional>> listarPorProfissional(@PathVariable Long idProfissional) {
        return ResponseEntity.ok(crudService.listarPorProfissional(idProfissional));
    }
}
