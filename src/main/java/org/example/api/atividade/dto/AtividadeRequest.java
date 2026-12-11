package org.example.api.atividade.dto;
import java.time.LocalDate;

public record AtividadeRequest(
		
		String titulo,
		String tipo,
		Long idDisciplina,
		LocalDate dataEntrega,
		String prioridade
		
) 
{
}
