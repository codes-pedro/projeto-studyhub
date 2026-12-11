package org.example.api.horario.controller;

import java.util.List;
import org.example.api.horario.dto.HorarioRequest;
import org.example.api.horario.dto.HorarioResponse;
import org.example.api.horario.repositorio.HorarioRepositorio;
import org.example.api.horario.service.HorarioService;

/**
 * Fachada de entrada para operações da grade semanal de horários.
 */
public class HorarioController {

    private final HorarioService service;

    public HorarioController() {
        this.service = new HorarioService(new HorarioRepositorio());
    }

    public HorarioController(HorarioService service) {
        this.service = service;
    }

    public HorarioResponse cadastrarHorario(Long idDisciplina, String diaSemana, String horarioTexto, String observacao) {
        return service.cadastrarHorario(new HorarioRequest(idDisciplina, diaSemana, horarioTexto, observacao));
    }

    public List<HorarioResponse> listarTodos() {
        return service.listarTodos();
    }

    public List<HorarioResponse> listarPorDia(String diaSemana) {
        return service.listarPorDia(diaSemana);
    }

    public HorarioResponse buscarProximaAula() {
        return service.buscarProximaAula();
    }

    public HorarioResponse atualizarHorario(Long idHorario, Long idDisciplina, String diaSemana, String horarioTexto, String observacao) {
        return service.atualizarHorario(idHorario, new HorarioRequest(idDisciplina, diaSemana, horarioTexto, observacao));
    }

    public void deletarHorario(Long idHorario) {
        service.deletarHorario(idHorario);
    }
}
