package org.example.infra.modulos.controller;

import org.example.infra.modulos.service.AtividadeService;

public class AtividadeController {
	
	private final AtividadeService atividadeService;
	
	public AtividadeController(AtividadeService atividadeService) {
		this.atividadeService = atividadeService;	
	}
	
	public void mostrarTodas() {
		atividadeService.ListarAtividades(null);
	}
	
	public void mostrarPendentes() {
		atividadeService.ListarAtividades(false);
	}
	
	public void mostrarConcluidas() {
		atividadeService.ListarAtividades(true);
	}

}
