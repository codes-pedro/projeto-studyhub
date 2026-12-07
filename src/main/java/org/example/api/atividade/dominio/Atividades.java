package org.example.infra.modulos.dominio;

import java.time.LocalDate;

public class Atividades {
	
	private Long id;
	private String titulo;
	private String tipo;
	private boolean status;
	private Long idDisciplina;
	private LocalDate dataEntrega;
	private String prioridade;
	
	public Atividades(Long id, String titulo, String tipo, boolean status, Long idDisciplina, LocalDate dataEntrega, String prioridade) {
		this.id = id;
		this.titulo = titulo;
		this.tipo = tipo;
		this.status = status;
		this.idDisciplina = idDisciplina;
		this.dataEntrega = dataEntrega;
		this.prioridade = prioridade;
	}

	public Long getId() {
		return id;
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
