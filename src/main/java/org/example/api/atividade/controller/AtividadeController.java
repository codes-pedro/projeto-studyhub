package org.example.api.atividade.controller;

import java.util.List;
import org.example.api.atividade.dto.AtividadeRequest;
import org.example.api.atividade.dto.AtividadeResponse;
import org.example.api.atividade.service.AtividadeService;

/**
 * Fachada de entrada para operações do módulo de atividades.
 */
public class AtividadeController {

    private final AtividadeService atividadeService;

    public AtividadeController() {
        this.atividadeService = new AtividadeService();
    }

    public AtividadeController(AtividadeService atividadeService) {
        this.atividadeService = atividadeService;
    }

    public AtividadeResponse criarAtividade(AtividadeRequest req) {
        return atividadeService.criarAtividade(req);
    }

    public AtividadeResponse alterarAtividade(Long id, AtividadeRequest req) {
        return atividadeService.alterarAtividade(id, req);
    }

    public AtividadeResponse alterarStatus(Long id, boolean concluida) {
        return atividadeService.alterarStatus(id, concluida);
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

    public int contarPendentes() {
        return atividadeService.contarPendentes();
    }

    public List<AtividadeResponse> listarProximasSemana() {
        return atividadeService.listarProximasSemana();
    }
}
