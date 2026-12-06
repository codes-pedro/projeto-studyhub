package org.example.infra.modulos.dto;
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
