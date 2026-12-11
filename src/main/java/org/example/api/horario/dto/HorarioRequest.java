package org.example.api.horario.dto;

public record HorarioRequest(
        Long idDisciplina,
        String diaSemana,
        String horarioTexto,
        String observacao
) {
}
