package org.example.api.horario.service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Comparator;
import java.util.List;
import org.example.api.horario.dominio.Horario;
import org.example.api.horario.dto.HorarioRequest;
import org.example.api.horario.dto.HorarioResponse;
import org.example.api.horario.repositorio.HorarioRepositorio;
import org.example.infra.exceptions.NaoEncontradoException;

/**
 * Regras de negócio e validação de horários semanais.
 */
public class HorarioService {

    private static final DateTimeFormatter HORA_FMT = DateTimeFormatter.ofPattern("H:mm");

    private final HorarioRepositorio repositorio;

    public HorarioService(HorarioRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public HorarioResponse cadastrarHorario(HorarioRequest req) {
        validarRequest(req);
        LocalTime[] intervalo = parseIntervalo(req.horarioTexto());
        String obs = normalizarObservacao(req.observacao());

        Horario novo = new Horario(req.idDisciplina(), req.diaSemana().trim(), intervalo[0], intervalo[1], obs);
        Horario salvo = repositorio.salvar(novo);
        return HorarioResponse.fromEntity(salvo);
    }

    public List<HorarioResponse> listarTodos() {
        return repositorio.listarTodos().stream()
                .map(HorarioResponse::fromEntity)
                .toList();
    }

    public List<HorarioResponse> listarPorDia(String diaSemana) {
        if (diaSemana == null || diaSemana.isBlank()) {
            return listarTodos();
        }
        return repositorio.listarPorDia(diaSemana.trim()).stream()
                .map(HorarioResponse::fromEntity)
                .toList();
    }

    public HorarioResponse buscarProximaAula() {
        List<Horario> todos = repositorio.listarTodos();
        if (todos.isEmpty()) {
            return null;
        }
        LocalDate hoje = LocalDate.now();
        LocalTime agora = LocalTime.now();

        for (int i = 0; i < 7; i++) {
            String dia = converterDia(hoje.plusDays(i).getDayOfWeek());
            if (dia.isEmpty()) {
                continue;
            }
            final int deslocamento = i;
            Horario proximo = todos.stream()
                    .filter(h -> h.getDiaSemana().equalsIgnoreCase(dia))
                    .filter(h -> deslocamento != 0 || h.getHoraInicio().isAfter(agora))
                    .min(Comparator.comparing(Horario::getHoraInicio))
                    .orElse(null);
            if (proximo != null) {
                return HorarioResponse.fromEntity(proximo);
            }
        }
        return null;
    }

    public HorarioResponse atualizarHorario(Long idHorario, HorarioRequest req) {
        if (idHorario == null || idHorario <= 0) {
            throw new IllegalArgumentException("ID do horário inválido.");
        }
        repositorio.buscarPorId(idHorario)
                .orElseThrow(() -> new NaoEncontradoException("Horário não encontrado."));
        validarRequest(req);
        LocalTime[] intervalo = parseIntervalo(req.horarioTexto());
        String obs = normalizarObservacao(req.observacao());

        Horario atualizado = new Horario(idHorario, req.idDisciplina(), null, req.diaSemana().trim(), intervalo[0], intervalo[1], obs);
        Horario salvo = repositorio.atualizar(atualizado);
        return HorarioResponse.fromEntity(salvo);
    }

    public void deletarHorario(Long idHorario) {
        if (idHorario == null || idHorario <= 0) {
            throw new IllegalArgumentException("ID do horário inválido.");
        }
        repositorio.buscarPorId(idHorario)
                .orElseThrow(() -> new NaoEncontradoException("Horário não encontrado."));
        repositorio.deletar(idHorario);
    }

    private void validarRequest(HorarioRequest req) {
        if (req == null) {
            throw new IllegalArgumentException("Dados do horário não informados.");
        }
        if (req.idDisciplina() == null || req.idDisciplina() <= 0) {
            throw new IllegalArgumentException("Selecione uma disciplina.");
        }
        if (req.diaSemana() == null || req.diaSemana().isBlank()) {
            throw new IllegalArgumentException("Selecione o dia da semana.");
        }
        if (req.horarioTexto() == null || req.horarioTexto().isBlank()) {
            throw new IllegalArgumentException("Informe o horário (ex: 19:00 - 20:40).");
        }
    }

    private LocalTime[] parseIntervalo(String horarioTexto) {
        String[] partes = horarioTexto.split("[-–—]");
        if (partes.length != 2) {
            throw new IllegalArgumentException("Formato de horário inválido. Use HH:mm - HH:mm (ex: 19:00 - 20:40).");
        }
        try {
            LocalTime inicio = LocalTime.parse(partes[0].trim(), HORA_FMT);
            LocalTime fim = LocalTime.parse(partes[1].trim(), HORA_FMT);
            if (!fim.isAfter(inicio)) {
                throw new IllegalArgumentException("A hora de término deve ser posterior à hora de início.");
            }
            return new LocalTime[]{inicio, fim};
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Formato de hora inválido. Use HH:mm - HH:mm (ex: 19:00 - 20:40).");
        }
    }

    private String normalizarObservacao(String observacao) {
        return (observacao == null || observacao.isBlank()) ? "" : observacao.trim();
    }

    private String converterDia(DayOfWeek dia) {
        return switch (dia) {
            case MONDAY -> "Segunda-feira";
            case TUESDAY -> "Terça-feira";
            case WEDNESDAY -> "Quarta-feira";
            case THURSDAY -> "Quinta-feira";
            case FRIDAY -> "Sexta-feira";
            default -> "";
        };
    }
}
