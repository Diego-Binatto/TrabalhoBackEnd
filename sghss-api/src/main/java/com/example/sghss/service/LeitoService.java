
package com.example.sghss.service;

import com.example.sghss.entity.Leito;
import java.util.List;

public interface LeitoService {
    Leito cadastrar(Leito l);
    Leito atualizar(Long id, Leito l);
    void deletar(Long id);
    List<Leito> listarTodos();
    List<Leito> listarPorStatus(Leito.StatusLeito status);
    Leito atualizarStatus(Long id, Leito.StatusLeito status);
}
