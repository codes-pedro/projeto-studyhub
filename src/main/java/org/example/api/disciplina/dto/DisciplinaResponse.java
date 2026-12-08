package org.example.api.disciplina.dto;

import org.example.api.disciplina.dominio.Disciplina;

public record DisciplinaResponse(Long idDisciplina, 
								 String nomeDisciplina, 
								 String nomeProfessor, 
								 Double nota) 
{
	public static DisciplinaResponse fromEntity(Disciplina d) {
		return new DisciplinaResponse(d.getIdDisciplina(), d.getNomeDisciplina(), d.getNomeProfessor(), d.getNota());
	}
}
