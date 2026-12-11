package org.example.api.disciplina.dto;

public record DisciplinaRequest(
        String nomeDisciplina,
        String nomeProfessor,
        Double notaPrimeiraUnidade,
        Double notaSegundaUnidade
) {
}
