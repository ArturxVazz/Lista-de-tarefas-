package com.br.Tarefas.Model;

import org.springframework.scheduling.support.SimpleTriggerContext;

import java.time.LocalDate;
import java.util.Date;

public class TaskDto {
    private String titulo;
    private String responsavel;
    private LocalDate dataDeTermino;
    private String detalhamento;

    public TaskDto() {
    }

    public TaskDto(String titulo, String responsavel, LocalDate dataDeTermino, String detalhamento) {
        this.titulo = titulo;
        this.responsavel = responsavel;
        this.dataDeTermino = dataDeTermino;
        this.detalhamento = detalhamento;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }

    public LocalDate getDataDeTermino() {
        return dataDeTermino;
    }

    public void setDataDeTermino(LocalDate dataDeTermino) {
        this.dataDeTermino = dataDeTermino;
    }

    public String getDetalhamento() {
        return detalhamento;
    }

    public void setDetalhamento(String detalhamento) {
        this.detalhamento = detalhamento;
    }
}
