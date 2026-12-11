package org.example.api.disciplina.dto;

import org.example.api.disciplina.dominio.Disciplina;

public record DisciplinaResponse(
        Long idDisciplina,
        String nomeDisciplina,
        String nomeProfessor,
        Double notaPrimeiraUnidade,
        Double notaSegundaUnidade,
        Double media
) {
    public static DisciplinaResponse fromEntity(Disciplina d, Double media) {
        return new DisciplinaResponse(
                d.getIdDisciplina(),
                d.getNomeDisciplina(),
                d.getNomeProfessor(),
                d.getNotaPrimeiraUnidade(),
                d.getNotaSegundaUnidade(),
                media
        );
    }

    @Override
    public String toString() {
        return nomeDisciplina != null ? nomeDisciplina : "";
    }
}
