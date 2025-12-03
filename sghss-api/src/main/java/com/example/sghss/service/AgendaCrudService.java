
package com.example.sghss.service;

import com.example.sghss.entity.AgendaProfissional;
import java.util.List;

public interface AgendaCrudService {
    AgendaProfissional criar(AgendaProfissional agenda);
    AgendaProfissional atualizar(Long id, AgendaProfissional agenda);
    void deletar(Long id);
    AgendaProfissional buscar(Long id);
    List<AgendaProfissional> listarPorProfissional(Long idProfissional);
}
