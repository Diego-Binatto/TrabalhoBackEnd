
package com.example.sghss.dto;

public class RelatorioAdministrativoDTO {

    private long totalPacientes;
    private long totalProfissionais;
    private long totalConsultas;
    private long totalConsultasHoje;
    private long totalExames;
    private long totalInternacoesAtivas;
    private long totalLeitos;
    private long leitosDisponiveis;
    private long leitosOcupados;
    private long leitosManutencao;

    public long getTotalPacientes() { return totalPacientes; }
    public void setTotalPacientes(long totalPacientes) { this.totalPacientes = totalPacientes; }

    public long getTotalProfissionais() { return totalProfissionais; }
    public void setTotalProfissionais(long totalProfissionais) { this.totalProfissionais = totalProfissionais; }

    public long getTotalConsultas() { return totalConsultas; }
    public void setTotalConsultas(long totalConsultas) { this.totalConsultas = totalConsultas; }

    public long getTotalConsultasHoje() { return totalConsultasHoje; }
    public void setTotalConsultasHoje(long totalConsultasHoje) { this.totalConsultasHoje = totalConsultasHoje; }

    public long getTotalExames() { return totalExames; }
    public void setTotalExames(long totalExames) { this.totalExames = totalExames; }

    public long getTotalInternacoesAtivas() { return totalInternacoesAtivas; }
    public void setTotalInternacoesAtivas(long totalInternacoesAtivas) { this.totalInternacoesAtivas = totalInternacoesAtivas; }

    public long getTotalLeitos() { return totalLeitos; }
    public void setTotalLeitos(long totalLeitos) { this.totalLeitos = totalLeitos; }

    public long getLeitosDisponiveis() { return leitosDisponiveis; }
    public void setLeitosDisponiveis(long leitosDisponiveis) { this.leitosDisponiveis = leitosDisponiveis; }

    public long getLeitosOcupados() { return leitosOcupados; }
    public void setLeitosOcupados(long leitosOcupados) { this.leitosOcupados = leitosOcupados; }

    public long getLeitosManutencao() { return leitosManutencao; }
    public void setLeitosManutencao(long leitosManutencao) { this.leitosManutencao = leitosManutencao; }
}
