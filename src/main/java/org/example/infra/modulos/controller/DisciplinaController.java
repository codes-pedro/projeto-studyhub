package org.example.infra.modulos.controller;

import java.util.List;
import org.example.infra.modulos.dto.DisciplinaRequest;
import org.example.infra.modulos.dto.DisciplinaResponse;
import org.example.infra.modulos.repositorio.DisciplinaRepositorio;
import org.example.infra.modulos.service.DisciplinaService;

// Classe responsavel por receber as chamadas da interface e repassar para o service
public class DisciplinaController {

	private final DisciplinaService service;

	public DisciplinaController() {
		DisciplinaRepositorio repositorio = new DisciplinaRepositorio();
		this.service = new DisciplinaService(repositorio);
	}

	public DisciplinaController(DisciplinaService service) {
		this.service = service;
	}

	public DisciplinaResponse cadastrarDisciplina(String nomeDisciplina, String nomeProfessor, Double nota) {
		DisciplinaRequest req = new DisciplinaRequest(nomeDisciplina, nomeProfessor, nota);
		return service.cadastrarDisciplina(req);
	}

	public List<DisciplinaResponse> listarTodas() {
		return service.listarTodas();
	}

	public List<DisciplinaResponse> buscarPorNome(String nomeDisciplina) {
		return service.buscarPorNome(nomeDisciplina);
	}

	public DisciplinaResponse buscarPorId(Long idDisciplina) {
		return service.buscarPorId(idDisciplina);
	}

	public DisciplinaResponse atualizarDisciplina(Long idDisciplina, String nomeDisciplina, String nomeProfessor,
			Double nota) {
		DisciplinaRequest req = new DisciplinaRequest(nomeDisciplina, nomeProfessor, nota);
		return service.atualizarDisciplina(idDisciplina, req);
	}

	public DisciplinaResponse atualizarNota(Long idDisciplina, Double novaNota) {
		return service.atualizarNota(idDisciplina, novaNota);
	}

	public void deletarDisciplina(Long idDisciplina) {
		service.deletarDisciplina(idDisciplina);
	}
}
