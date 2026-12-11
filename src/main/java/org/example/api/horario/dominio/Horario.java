package org.example.api.horario.dominio;

import java.time.LocalTime;

/**
 * Entidade de domínio para uma aula na grade semanal de horários.
 */
public class Horario {

    private Long idHorario;
    private Long idDisciplina;
    private String nomeDisciplina;
    private String diaSemana;
    private LocalTime horaInicio;
    private LocalTime horaFim;
    private String observacao;

    public Horario(Long idHorario, Long idDisciplina, String nomeDisciplina,
                   String diaSemana, LocalTime horaInicio, LocalTime horaFim, String observacao) {
        this.idHorario = idHorario;
        this.idDisciplina = idDisciplina;
        this.nomeDisciplina = nomeDisciplina;
        this.diaSemana = diaSemana;
        this.horaInicio = horaInicio;
        this.horaFim = horaFim;
        this.observacao = observacao;
    }

    public Horario(Long idDisciplina, String diaSemana, LocalTime horaInicio, LocalTime horaFim, String observacao) {
        this(null, idDisciplina, null, diaSemana, horaInicio, horaFim, observacao);
    }

    public Long getIdHorario() {
        return idHorario;
    }

    public void setIdHorario(Long idHorario) {
        this.idHorario = idHorario;
    }

    public Long getIdDisciplina() {
        return idDisciplina;
    }

    public void setIdDisciplina(Long idDisciplina) {
        this.idDisciplina = idDisciplina;
    }

    public String getNomeDisciplina() {
        return nomeDisciplina;
    }

    public void setNomeDisciplina(String nomeDisciplina) {
        this.nomeDisciplina = nomeDisciplina;
    }

    public String getDiaSemana() {
        return diaSemana;
    }

    public void setDiaSemana(String diaSemana) {
        this.diaSemana = diaSemana;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public LocalTime getHoraFim() {
        return horaFim;
    }

    public void setHoraFim(LocalTime horaFim) {
        this.horaFim = horaFim;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }
}
