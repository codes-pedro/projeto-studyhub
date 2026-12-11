package org.example.api.atividade.dominio;

import java.time.LocalDate;

/**
 * Entidade de domínio que representa uma atividade acadêmica.
 */
public class Atividades {

    private Long id;
    private String titulo;
    private String tipo;
    private boolean status;
    private Long idDisciplina;
    private String nomeDisciplina;
    private LocalDate dataEntrega;
    private String prioridade;

    public Atividades(Long id, String titulo, String tipo, boolean status,
                      Long idDisciplina, String nomeDisciplina, LocalDate dataEntrega, String prioridade) {
        this.id = id;
        this.titulo = titulo;
        this.tipo = tipo;
        this.status = status;
        this.idDisciplina = idDisciplina;
        this.nomeDisciplina = nomeDisciplina;
        this.dataEntrega = dataEntrega;
        this.prioridade = prioridade;
    }

    public Atividades(String titulo, String tipo, Long idDisciplina, LocalDate dataEntrega, String prioridade) {
        this(null, titulo, tipo, false, idDisciplina, null, dataEntrega, prioridade);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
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

    public LocalDate getDataEntrega() {
        return dataEntrega;
    }

    public void setDataEntrega(LocalDate dataEntrega) {
        this.dataEntrega = dataEntrega;
    }

    public String getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(String prioridade) {
        this.prioridade = prioridade;
    }
}
