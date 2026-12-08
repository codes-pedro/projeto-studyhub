package org.example.api.disciplina.dominio;

// Classe responsavel por criar/instanciar a entidade de disciplina
public class Disciplina {

	private Long idDisciplina;
	private String nomeDisciplina;
	private String nomeProfessor;
	private Double nota;

	public Disciplina() {
	}

	public Disciplina(Long idDisciplina, String nomeDisciplina, String nomeProfessor) {
		this(idDisciplina, nomeDisciplina, nomeProfessor, null);
	}

	public Disciplina(Long idDisciplina, String nomeDisciplina, String nomeProfessor, Double nota) {
		this.idDisciplina = idDisciplina;
		this.nomeDisciplina = nomeDisciplina;
		this.nomeProfessor = nomeProfessor;
		this.nota = nota;
	}

	public Disciplina(String nomeDisciplina, String nomeProfessor, Double nota) {
		this(null, nomeDisciplina, nomeProfessor, nota);
	}

	public void atualizarDados(String nomeDisciplina, String nomeProfessor, Double nota) {
		if (nomeDisciplina != null && !nomeDisciplina.isBlank()) {
			this.nomeDisciplina = nomeDisciplina.trim();
		}
		if (nomeProfessor != null && !nomeProfessor.isBlank()) {
			this.nomeProfessor = nomeProfessor.trim();
		}
		if (nota != null) {
			this.nota = nota;
		}
	}

	public void atualizarNota(Double novaNota) {
		this.nota = novaNota;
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

	public String getNomeProfessor() {
		return nomeProfessor;
	}

	public void setNomeProfessor(String nomeProfessor) {
		this.nomeProfessor = nomeProfessor;
	}

	public Double getNota() {
		return nota;
	}

	public void setNota(Double nota) {
		this.nota = nota;
	}
}
