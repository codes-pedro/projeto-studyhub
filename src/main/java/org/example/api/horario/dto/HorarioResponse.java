package org.example.api.horario.dto;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import org.example.api.horario.dominio.Horario;

public record HorarioResponse(
        Long idHorario,
        Long idDisciplina,
        String nomeDisciplina,
        String diaSemana,
        LocalTime horaInicio,
        LocalTime horaFim,
        String observacao
) {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("HH:mm");

    public static HorarioResponse fromEntity(Horario h) {
        return new HorarioResponse(
                h.getIdHorario(),
                h.getIdDisciplina(),
                h.getNomeDisciplina(),
                h.getDiaSemana(),
                h.getHoraInicio(),
                h.getHoraFim(),
                h.getObservacao()
        );
    }

    public String horarioFormatado() {
        return horaInicio.format(FMT) + " – " + horaFim.format(FMT);
    }

    @Override
    public String toString() {
        return diaSemana + " | " + horarioFormatado() + " - " + (nomeDisciplina != null ? nomeDisciplina : "");
    }
}
