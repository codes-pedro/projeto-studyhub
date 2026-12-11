package org.example.api.atividade.service;

import java.time.LocalDate;
import java.util.List;
import org.example.api.atividade.dominio.Atividades;
import org.example.api.atividade.dto.AtividadeRequest;
import org.example.api.atividade.dto.AtividadeResponse;
import org.example.api.atividade.repositorio.AtividadeRepositorio;
import org.example.infra.exceptions.NaoEncontradoException;

/**
 * Regras de negócio para o módulo de atividades acadêmicas.
 */
public class AtividadeService {

    private final AtividadeRepositorio repositorio;

    public AtividadeService() {
        this(new AtividadeRepositorio());
    }

    public AtividadeService(AtividadeRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public AtividadeResponse criarAtividade(AtividadeRequest req) {
        validarRequest(req);
        String prioridade = (req.prioridade() == null || req.prioridade().isBlank())
                ? "Normal"
                : req.prioridade().trim();
        Atividades nova = new Atividades(
                req.titulo().trim(),
                req.tipo().trim(),
                req.idDisciplina(),
                req.dataEntrega(),
                prioridade
        );
        Atividades salva = repositorio.criarAtividade(nova);
        return AtividadeResponse.fromEntity(salva);
    }

    public AtividadeResponse alterarAtividade(Long id, AtividadeRequest req) {
        buscarEntidadePorId(id);
        validarRequest(req);
        String prioridade = (req.prioridade() == null || req.prioridade().isBlank())
                ? "Normal"
                : req.prioridade().trim();
        Atividades atualizada = new Atividades(
                id,
                req.titulo().trim(),
                req.tipo().trim(),
                false,
                req.idDisciplina(),
                null,
                req.dataEntrega(),
                prioridade
        );
        Atividades salva = repositorio.alterarAtividade(atualizada);
        return AtividadeResponse.fromEntity(salva);
    }

    public AtividadeResponse alterarStatus(Long id, boolean status) {
        buscarEntidadePorId(id);
        Atividades salva = repositorio.alterarStatus(id, status);
        return AtividadeResponse.fromEntity(salva);
    }

    public void excluirAtividade(Long id) {
        buscarEntidadePorId(id);
        repositorio.excluirAtividade(id);
    }

    public List<AtividadeResponse> listarAtividades(Boolean status) {
        return repositorio.listarAtividades(status).stream()
                .map(AtividadeResponse::fromEntity)
                .toList();
    }

    public AtividadeResponse buscarAtividadePorId(Long id) {
        return AtividadeResponse.fromEntity(buscarEntidadePorId(id));
    }

    public int contarPendentes() {
        return repositorio.listarAtividades(false).size();
    }

    public List<AtividadeResponse> listarProximasSemana() {
        LocalDate hoje = LocalDate.now();
        LocalDate limite = hoje.plusDays(7);
        return repositorio.listarAtividades(false).stream()
                .filter(a -> a.getDataEntrega() != null
                        && !a.getDataEntrega().isBefore(hoje)
                        && !a.getDataEntrega().isAfter(limite))
                .map(AtividadeResponse::fromEntity)
                .toList();
    }

    private Atividades buscarEntidadePorId(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("O ID da atividade é obrigatório.");
        }
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new NaoEncontradoException("Atividade não encontrada."));
    }

    private void validarRequest(AtividadeRequest req) {
        if (req == null) {
            throw new IllegalArgumentException("Dados da atividade não informados.");
        }
        if (req.titulo() == null || req.titulo().isBlank()) {
            throw new IllegalArgumentException("O título é obrigatório.");
        }
        if (req.tipo() == null || req.tipo().isBlank()) {
            throw new IllegalArgumentException("O tipo é obrigatório.");
        }
        if (req.idDisciplina() == null) {
            throw new IllegalArgumentException("A disciplina é obrigatória.");
        }
    }
}
