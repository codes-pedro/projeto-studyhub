package org.example.infra.modulos.service;

import java.util.concurrent.atomic.AtomicLong;
import org.example.infra.modulos.dominio.Atividades;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.example.infra.modulos.dto.AtividadeRequest;
import org.example.infra.modulos.dto.AtividadeResponse;
import org.example.infra.modulos.repository.AtividadeRepository;

public class AtividadeService {

	private final List<Atividades> atividades = new ArrayList<>();
	private final AtomicLong proximoId = new AtomicLong(1);
	private final AtividadeRepository repository = new AtividadeRepository();

	public AtividadeResponse criarAtividade(AtividadeRequest req) {
		// validação dos atributos das atividades
		if (req.titulo() == null || req.titulo().isBlank()) {
			throw new IllegalArgumentException("O titulo é obrigatorio");
		}
		if (req.tipo() == null || req.tipo().isBlank()) {
			throw new IllegalArgumentException("O tipo é obrigatorio");
		}
		if (req.idDisciplina() == null) {
			throw new IllegalArgumentException("a disciplina é obrigatorio");
		}

		try {
			Long idGerado = repository.criarAtividade(req);
			return new AtividadeResponse(idGerado, req.titulo(), req.tipo(), false, req.idDisciplina(), null,
					req.dataEntrega(), req.prioridade());

		} catch (SQLException e) {
			throw new IllegalArgumentException("Erro ao criar atividade: ", e);
		}
	}

	public AtividadeResponse alterarAtividade(Long id, AtividadeRequest req) {

		if (id == null) {
			throw new IllegalArgumentException("A o id da atividade é obrigátorio");
		}
		if (req.titulo() == null || req.titulo().isBlank()) {
			throw new IllegalArgumentException("O titulo é obrigatorio");
		}
		if (req.tipo() == null || req.tipo().isBlank()) {
			throw new IllegalArgumentException("O tipo é obrigatorio");
		}
		if (req.idDisciplina() == null) {
			throw new IllegalArgumentException("a disciplina é obrigatorio");
		}

		try {
			boolean atualizou = repository.alterarAtividade(id, req);
			if (!atualizou) {
				throw new IllegalArgumentException("Não foi possível alterar a atividade com id: " + id);
			}
			return new AtividadeResponse(id, req.titulo(), req.tipo(), false, req.idDisciplina(), null,
					req.dataEntrega(), req.prioridade());
		} catch (SQLException e) {
			throw new IllegalArgumentException("Erro ao alterar a atividade com o id " + id + ":", e);
		}
	}

	public void excluirAtividade(Long id) {

		if (id == null) {
			throw new IllegalArgumentException("o id da atividade é obrigatorio");
		}

		try {
			boolean excluiu = repository.excluirAtividade(id);
			if (!excluiu) {
				throw new IllegalArgumentException("Não foi possível excluir a atividade com id: " + id);
			}
		} catch (SQLException e) {
			throw new IllegalArgumentException("Erro ao excluir a atividade com o id " + id + ":", e);
		}
	}

	public List<AtividadeResponse> listarAtividades(Boolean status) {

		List<AtividadeResponse> atividades = new ArrayList<>();
		try {
			atividades = repository.listarAtividades(status);
		} catch (SQLException e) {
			throw new IllegalArgumentException("Erro ao listar as atividades:", e);

		}
		return atividades;
	}

	public AtividadeResponse buscarAtividadePorId(Long id) {

		if (id == null) {
			throw new IllegalArgumentException("O id da atividade é obrigatorio");
		}

		try {
			AtividadeResponse atividade = repository.buscarid(id);
			if (atividade == null) {
				throw new IllegalArgumentException("Não foi possível encontrar a atividade com id: " + id);
			}
			return atividade;
		} catch (SQLException e) {
			throw new IllegalArgumentException("Erro ao buscar a atividade com o id " + id + ":", e);
		}
	}

}
