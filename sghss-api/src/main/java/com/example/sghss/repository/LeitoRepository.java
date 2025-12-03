package com.example.sghss.repository;

import com.example.sghss.entity.Leito;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeitoRepository extends JpaRepository<Leito, Long> {
    List<Leito> findByStatus(Leito.StatusLeito status);
}
