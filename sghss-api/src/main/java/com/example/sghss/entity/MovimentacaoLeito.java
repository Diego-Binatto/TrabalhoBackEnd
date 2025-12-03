
package com.example.sghss.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "movimentacao_leito")
public class MovimentacaoLeito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Leito leito;

    private LocalDateTime dataHora;

    private String acao;

    public Long getId() { return id; }
    public Leito getLeito() { return leito; }
    public void setLeito(Leito leito) { this.leito = leito; }
    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }
    public String getAcao() { return acao; }
    public void setAcao(String acao) { this.acao = acao; }
}
