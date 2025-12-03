
package com.example.sghss.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class RelatorioFinanceiroDTO {

    private LocalDate dataInicio;
    private LocalDate dataFim;
    private long totalConsultas;
    private long totalExames;
    private long totalInternacoes;
    private BigDecimal faturamentoConsultas;
    private BigDecimal faturamentoExames;
    private BigDecimal faturamentoInternacoes;
    private BigDecimal faturamentoTotal;

    public LocalDate getDataInicio() { return dataInicio; }
    public void setDataInicio(LocalDate dataInicio) { this.dataInicio = dataInicio; }

    public LocalDate getDataFim() { return dataFim; }
    public void setDataFim(LocalDate dataFim) { this.dataFim = dataFim; }

    public long getTotalConsultas() { return totalConsultas; }
    public void setTotalConsultas(long totalConsultas) { this.totalConsultas = totalConsultas; }

    public long getTotalExames() { return totalExames; }
    public void setTotalExames(long totalExames) { this.totalExames = totalExames; }

    public long getTotalInternacoes() { return totalInternacoes; }
    public void setTotalInternacoes(long totalInternacoes) { this.totalInternacoes = totalInternacoes; }

    public BigDecimal getFaturamentoConsultas() { return faturamentoConsultas; }
    public void setFaturamentoConsultas(BigDecimal faturamentoConsultas) { this.faturamentoConsultas = faturamentoConsultas; }

    public BigDecimal getFaturamentoExames() { return faturamentoExames; }
    public void setFaturamentoExames(BigDecimal faturamentoExames) { this.faturamentoExames = faturamentoExames; }

    public BigDecimal getFaturamentoInternacoes() { return faturamentoInternacoes; }
    public void setFaturamentoInternacoes(BigDecimal faturamentoInternacoes) { this.faturamentoInternacoes = faturamentoInternacoes; }

    public BigDecimal getFaturamentoTotal() { return faturamentoTotal; }
    public void setFaturamentoTotal(BigDecimal faturamentoTotal) { this.faturamentoTotal = faturamentoTotal; }
}
