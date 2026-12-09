package br.com.senai.chamados.dto;

import br.com.senai.chamados.domain.Categoria;
import br.com.senai.chamados.domain.PrioridadeChamado;

import java.time.LocalDateTime;

public record ChamadoResponse(
        Long id,
        String titulo,
        String descricao,
        String local,
        PrioridadeChamado prioridadeChamado,
        LocalDateTime dataHoraInicio,
        Categoria categoria) {}
