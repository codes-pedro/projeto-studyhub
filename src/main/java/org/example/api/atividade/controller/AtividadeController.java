package org.example.infra.modulos.controller;

import java.util.List;
import org.example.infra.modulos.dto.AtividadeRequest;
import org.example.infra.modulos.dto.AtividadeResponse;
import org.example.infra.modulos.service.AtividadeService;

public class AtividadeController {
	
	private final AtividadeService atividadeService;
	
	public AtividadeController(AtividadeService atividadeService) {
		this.atividadeService = atividadeService;	
	}
	
	public AtividadeResponse criarAtividade(AtividadeRequest req) {
		return atividadeService.criarAtividade(req);
	}
	
	public AtividadeResponse alterarAtividade(Long id, AtividadeRequest req) {
		return atividadeService.alterarAtividade(id, req);
	}
	
	public void excluirAtividade(Long id) {
		atividadeService.excluirAtividade(id);
	}
	
	
	public List<AtividadeResponse> mostrarTodas() {
		return atividadeService.listarAtividades(null);
	}
	
	public List<AtividadeResponse> mostrarPendentes() {
		return atividadeService.listarAtividades(false);
	}
	
	public List<AtividadeResponse> mostrarConcluidas() {
		return atividadeService.listarAtividades(true);
	}

}
