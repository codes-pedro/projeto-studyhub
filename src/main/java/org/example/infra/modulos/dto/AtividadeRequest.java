package org.example.infra.modulos.dto;
import java.time.LocalDate;

public record AtividadeRequest(
		
		String titulo,
		String descricao,
		String tipo,
		boolean status,
		Long idDisciplina,
		LocalDate dataEntrega
		
) 
{
}
