package org.example.api.atividade.dto;

import java.time.LocalDate;
import org.example.api.atividade.dominio.Atividades;

public record AtividadeResponse(
        Long id,
        String titulo,
        String tipo,
        boolean status,
        Long idDisciplina,
        String nomeDisciplina,
        LocalDate dataEntrega,
        String prioridade
) {
    public static AtividadeResponse fromEntity(Atividades a) {
        return new AtividadeResponse(
                a.getId(),
                a.getTitulo(),
                a.getTipo(),
                a.isStatus(),
                a.getIdDisciplina(),
                a.getNomeDisciplina(),
                a.getDataEntrega(),
                a.getPrioridade()
        );
    }
}
