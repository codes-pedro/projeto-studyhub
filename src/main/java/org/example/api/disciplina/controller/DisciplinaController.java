package org.example.api.disciplina.controller;

import java.util.List;
import org.example.api.disciplina.dto.DisciplinaRequest;
import org.example.api.disciplina.dto.DisciplinaResponse;
import org.example.api.disciplina.repositorio.DisciplinaRepositorio;
import org.example.api.disciplina.service.DisciplinaService;

/**
 * Fachada de entrada para operações de disciplina e notas utilizadas pelas telas.
 */
public class DisciplinaController {

    private final DisciplinaService service;

    public DisciplinaController() {
        this.service = new DisciplinaService(new DisciplinaRepositorio());
    }

    public DisciplinaController(DisciplinaService service) {
        this.service = service;
    }

    public DisciplinaResponse cadastrarDisciplina(String nomeDisciplina, String nomeProfessor) {
        DisciplinaRequest request = new DisciplinaRequest(nomeDisciplina, nomeProfessor, null, null);
        return service.cadastrarDisciplina(request);
    }

    public List<DisciplinaResponse> listarTodas() {
        return service.listarTodas();
    }

    public List<DisciplinaResponse> buscarPorNome(String termo) {
        return service.buscarPorNome(termo);
    }

    public DisciplinaResponse buscarPorId(Long idDisciplina) {
        return service.buscarPorId(idDisciplina);
    }

    public DisciplinaResponse atualizarDisciplina(Long idDisciplina, String nomeDisciplina, String nomeProfessor) {
        DisciplinaRequest request = new DisciplinaRequest(nomeDisciplina, nomeProfessor, null, null);
        return service.atualizarDisciplina(idDisciplina, request);
    }

    public DisciplinaResponse atualizarUnidade(Long idDisciplina, int unidade, Double novaNota) {
        return service.atualizarUnidade(idDisciplina, unidade, novaNota);
    }

    public Double calcularMediaGeral() {
        return service.calcularMediaGeral();
    }

    public void deletarDisciplina(Long idDisciplina) {
        service.deletarDisciplina(idDisciplina);
    }
}
