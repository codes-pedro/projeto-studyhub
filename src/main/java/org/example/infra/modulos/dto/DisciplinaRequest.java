package org.example.infra.modulos.dto;

public record DisciplinaRequest(
		String nomeDisciplina,
		String nomeProfessor,
		Double nota
) {
}
