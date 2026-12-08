package org.example.api.disciplina.controller;

import java.util.List;
import org.example.api.disciplina.dto.DisciplinaRequest;
import org.example.api.disciplina.dto.DisciplinaResponse;
import org.example.api.disciplina.repositorio.DisciplinaRepositorio;
import org.example.api.disciplina.service.DisciplinaService;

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
		DisciplinaRequest request = new DisciplinaRequest(nomeDisciplina, nomeProfessor, nota);
		return service.cadastrarDisciplina(request);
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

	public DisciplinaResponse atualizarDisciplina(Long idDisciplina, String nomeDisciplina, String nomeProfessor, Double nota) {
		DisciplinaRequest request = new DisciplinaRequest(nomeDisciplina, nomeProfessor, nota);
		return service.atualizarDisciplina(idDisciplina, request);
	}

	public DisciplinaResponse atualizarNota(Long idDisciplina, Double novaNota) {
		return service.atualizarNota(idDisciplina, novaNota);
	}

	public DisciplinaResponse calcularESalvarMediaPonderada(Long idDisciplina, List<Double> notas, List<Double> pesos) {
		return service.calcularESalvarMediaPonderada(idDisciplina, notas, pesos);
	}

	public void deletarDisciplina(Long idDisciplina) {
		service.deletarDisciplina(idDisciplina);
	}
}
