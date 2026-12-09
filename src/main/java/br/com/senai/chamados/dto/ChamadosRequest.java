package br.com.senai.chamados.dto;

import br.com.senai.chamados.domain.Categoria;
import br.com.senai.chamados.domain.PrioridadeChamado;

import java.time.LocalDateTime;

public record ChamadosRequest(
    @NotBlank String titulo,
    @NotBlank String descricao,
    @NotBlank String local,
    @NotBlank PrioridadeChamado prioridadeChamado,
    @NotBlank LocalDateTime dataHoraInicio,
    @NotBlank Categoria categoriaId) {}

