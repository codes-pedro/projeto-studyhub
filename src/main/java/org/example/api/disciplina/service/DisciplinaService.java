package org.example.api.disciplina.service;

import java.util.ArrayList;
import java.util.List;
import org.example.infra.exceptions.NaoEncontradoException;
import org.example.api.disciplina.dominio.Disciplina;
import org.example.api.disciplina.dto.DisciplinaRequest;
import org.example.api.disciplina.dto.DisciplinaResponse;
import org.example.api.disciplina.repositorio.DisciplinaRepositorio;

// Classe responsavel pelas regras de negocio e validacoes das disciplinas
public class DisciplinaService {

	private final DisciplinaRepositorio repositorio;

	public DisciplinaService(DisciplinaRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	public DisciplinaResponse cadastrarDisciplina(DisciplinaRequest req) {
		if (req == null) {
			throw new IllegalArgumentException("Dados da disciplina não informados.");
		}
		validarNome(req.nomeDisciplina());
		validarNota(req.nota());
		String nomeLimpo = req.nomeDisciplina().trim();
		String professorLimpo = req.nomeProfessor() != null ? req.nomeProfessor().trim() : null;
		verificarDuplicidade(nomeLimpo, null);
		Disciplina nova = new Disciplina(nomeLimpo, professorLimpo, req.nota());
		Disciplina salva = repositorio.salvar(nova);
		return DisciplinaResponse.fromEntity(salva);
	}

	public List<DisciplinaResponse> listarTodas() {
		List<DisciplinaResponse> respostas = new ArrayList<>();
		for (Disciplina d : repositorio.listarTodas()) {
			respostas.add(DisciplinaResponse.fromEntity(d));
		}
		return respostas;
	}

	public List<DisciplinaResponse> buscarPorNome(String nomeDisciplina) {
		if (nomeDisciplina == null || nomeDisciplina.isBlank()) {
			return listarTodas();
		}
		List<DisciplinaResponse> respostas = new ArrayList<>();
		for (Disciplina d : repositorio.buscarPorNome(nomeDisciplina.trim())) {
			respostas.add(DisciplinaResponse.fromEntity(d));
		}
		return respostas;
	}

	public DisciplinaResponse buscarPorId(Long idDisciplina) {
		return DisciplinaResponse.fromEntity(buscarEntidadePorId(idDisciplina));
	}

	public DisciplinaResponse atualizarDisciplina(Long idDisciplina, DisciplinaRequest req) {
		if (req == null) {
			throw new IllegalArgumentException("Dados de atualizacao nao informados.");
		}
		Disciplina existente = buscarEntidadePorId(idDisciplina);
		if (req.nomeDisciplina() != null && !req.nomeDisciplina().isBlank()) {
			String novoNome = req.nomeDisciplina().trim();
			verificarDuplicidade(novoNome, idDisciplina);
		}
		validarNota(req.nota());
		existente.atualizarDados(req.nomeDisciplina(), req.nomeProfessor(), req.nota());
		repositorio.atualizar(existente);
		return DisciplinaResponse.fromEntity(existente);
	}

	public DisciplinaResponse atualizarNota(Long idDisciplina, Double novaNota) {
		Disciplina existente = buscarEntidadePorId(idDisciplina);
		validarNota(novaNota);
		existente.atualizarNota(novaNota);
		repositorio.definirNota(idDisciplina, novaNota);
		return DisciplinaResponse.fromEntity(existente);
	}

	public void deletarDisciplina(Long idDisciplina) {
		buscarEntidadePorId(idDisciplina);
		repositorio.deletar(idDisciplina);
	}

	private Disciplina buscarEntidadePorId(Long idDisciplina) {
		if (idDisciplina == null || idDisciplina <= 0) {
			throw new IllegalArgumentException("ID da disciplina invalido.");
		}
		return repositorio.buscarPorId(idDisciplina)
				.orElseThrow(() -> new NaoEncontradoException("Disciplina nao encontrada."));
	}

	private void validarNome(String nome) {
		if (nome == null || nome.isBlank()) {
			throw new IllegalArgumentException("O nome da disciplina e obrigatorio.");
		}
	}

	private void validarNota(Double nota) {
		if (nota != null && (nota < 0.0 || nota > 10.0)) {
			throw new IllegalArgumentException("A nota deve estar entre 0 e 10.");
		}
	}

	private void verificarDuplicidade(String nomeDisciplina, Long idIgnorar) {
		for (Disciplina d : repositorio.listarTodas()) {
			boolean mesmoId = idIgnorar != null && d.getIdDisciplina().equals(idIgnorar);
			if (!mesmoId && d.getNomeDisciplina().equalsIgnoreCase(nomeDisciplina)) {
				throw new IllegalArgumentException("Ja existe uma disciplina cadastrada com esse nome.");
			}
		}
	}
}
