package org.example.api.disciplina.service;

import java.util.ArrayList;
import java.util.List;
import org.example.api.disciplina.dominio.Disciplina;
import org.example.api.disciplina.dto.DisciplinaRequest;
import org.example.api.disciplina.dto.DisciplinaResponse;
import org.example.api.disciplina.repositorio.DisciplinaRepositorio;
import org.example.infra.exceptions.NaoEncontradoException;

/**
 * Camada de regras de negócio e cálculo de média das disciplinas.
 */
public class DisciplinaService {

    private static final String PROFESSOR_PADRAO = "Professor não informado";

    private final DisciplinaRepositorio repositorio;

    public DisciplinaService(DisciplinaRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public DisciplinaResponse cadastrarDisciplina(DisciplinaRequest req) {
        if (req == null) {
            throw new IllegalArgumentException("Dados da disciplina não informados.");
        }
        validarNome(req.nomeDisciplina());
        validarNota(req.notaPrimeiraUnidade());
        validarNota(req.notaSegundaUnidade());

        String nomeLimpo = req.nomeDisciplina().trim();
        String professorLimpo = normalizarProfessor(req.nomeProfessor());
        verificarDuplicidade(nomeLimpo, null);

        Disciplina nova = new Disciplina(nomeLimpo, professorLimpo, req.notaPrimeiraUnidade(), req.notaSegundaUnidade());
        Disciplina salva = repositorio.salvar(nova);
        return toResponse(salva);
    }

    public List<DisciplinaResponse> listarTodas() {
        List<DisciplinaResponse> respostas = new ArrayList<>();
        for (Disciplina d : repositorio.listarTodas()) {
            respostas.add(toResponse(d));
        }
        return respostas;
    }

    public List<DisciplinaResponse> buscarPorNome(String termo) {
        if (termo == null || termo.isBlank()) {
            return listarTodas();
        }
        List<DisciplinaResponse> respostas = new ArrayList<>();
        for (Disciplina d : repositorio.buscarPorNomeOuProfessor(termo.trim())) {
            respostas.add(toResponse(d));
        }
        return respostas;
    }

    public DisciplinaResponse buscarPorId(Long idDisciplina) {
        return toResponse(buscarEntidadePorId(idDisciplina));
    }

    public DisciplinaResponse atualizarDisciplina(Long idDisciplina, DisciplinaRequest req) {
        if (req == null) {
            throw new IllegalArgumentException("Dados de atualização não informados.");
        }
        Disciplina existente = buscarEntidadePorId(idDisciplina);
        if (req.nomeDisciplina() != null) {
            validarNome(req.nomeDisciplina());
            verificarDuplicidade(req.nomeDisciplina().trim(), idDisciplina);
        }
        String professorNormalizado = req.nomeProfessor() != null
                ? normalizarProfessor(req.nomeProfessor())
                : existente.getNomeProfessor();

        existente.atualizarDados(req.nomeDisciplina(), professorNormalizado);
        repositorio.atualizar(existente);
        return toResponse(existente);
    }

    public DisciplinaResponse atualizarUnidade(Long idDisciplina, int unidade, Double valorNota) {
        if (unidade != 1 && unidade != 2) {
            throw new IllegalArgumentException("Unidade inválida. Informe 1 ou 2.");
        }
        validarNota(valorNota);
        Disciplina existente = buscarEntidadePorId(idDisciplina);

        Double nota1 = existente.getNotaPrimeiraUnidade();
        Double nota2 = existente.getNotaSegundaUnidade();
        if (unidade == 1) {
            nota1 = valorNota;
        } else {
            nota2 = valorNota;
        }

        existente.atualizarNotas(nota1, nota2);
        repositorio.definirNotas(idDisciplina, nota1, nota2);
        return toResponse(existente);
    }

    public void deletarDisciplina(Long idDisciplina) {
        buscarEntidadePorId(idDisciplina);
        repositorio.deletar(idDisciplina);
    }

    /**
     * Calcula a média apenas quando as duas unidades estiverem preenchidas; caso contrário retorna null.
     */
    public Double calcularMedia(Double notaPrimeiraUnidade, Double notaSegundaUnidade) {
        if (notaPrimeiraUnidade != null && notaSegundaUnidade != null) {
            return (notaPrimeiraUnidade + notaSegundaUnidade) / 2.0;
        }
        return null;
    }

    /**
     * Calcula a média geral considerando apenas disciplinas que já possuem ambas as notas lançadas.
     */
    public Double calcularMediaGeral() {
        double soma = 0.0;
        int qtd = 0;
        for (Disciplina d : repositorio.listarTodas()) {
            Double media = calcularMedia(d.getNotaPrimeiraUnidade(), d.getNotaSegundaUnidade());
            if (media != null) {
                soma += media;
                qtd++;
            }
        }
        return qtd > 0 ? (soma / qtd) : null;
    }

    private DisciplinaResponse toResponse(Disciplina d) {
        Double media = calcularMedia(d.getNotaPrimeiraUnidade(), d.getNotaSegundaUnidade());
        return DisciplinaResponse.fromEntity(d, media);
    }

    private Disciplina buscarEntidadePorId(Long idDisciplina) {
        if (idDisciplina == null || idDisciplina <= 0) {
            throw new IllegalArgumentException("ID da disciplina inválido.");
        }
        return repositorio.buscarPorId(idDisciplina)
                .orElseThrow(() -> new NaoEncontradoException("Disciplina não encontrada."));
    }

    private void validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome da disciplina é obrigatório.");
        }
    }

    private String normalizarProfessor(String nomeProfessor) {
        if (nomeProfessor == null || nomeProfessor.isBlank()) {
            return PROFESSOR_PADRAO;
        }
        return nomeProfessor.trim();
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
                throw new IllegalArgumentException("Já existe uma disciplina cadastrada com esse nome.");
            }
        }
    }
}
