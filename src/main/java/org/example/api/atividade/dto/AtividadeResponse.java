package org.example.infra.modulos.dto;

import java.time.LocalDate;

public record AtividadeResponse(
		
		Long id,
		String titulo,
		String tipo,
		boolean status,
		Long idDisciplina,
		String nomeDiscicplina,
		LocalDate dataEntrega,
		String prioridade

) 
{
}
