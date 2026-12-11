package org.example.api.disciplina.dominio;

/**
 * Entidade de domínio que representa uma disciplina e suas notas de unidade.
 */
public class Disciplina {

    private Long idDisciplina;
    private String nomeDisciplina;
    private String nomeProfessor;
    private Double notaPrimeiraUnidade;
    private Double notaSegundaUnidade;

    public Disciplina() {
    }

    public Disciplina(Long idDisciplina, String nomeDisciplina, String nomeProfessor,
                      Double notaPrimeiraUnidade, Double notaSegundaUnidade) {
        this.idDisciplina = idDisciplina;
        this.nomeDisciplina = nomeDisciplina;
        this.nomeProfessor = nomeProfessor;
        this.notaPrimeiraUnidade = notaPrimeiraUnidade;
        this.notaSegundaUnidade = notaSegundaUnidade;
    }

    public Disciplina(String nomeDisciplina, String nomeProfessor,
                      Double notaPrimeiraUnidade, Double notaSegundaUnidade) {
        this(null, nomeDisciplina, nomeProfessor, notaPrimeiraUnidade, notaSegundaUnidade);
    }

    public void atualizarDados(String nomeDisciplina, String nomeProfessor) {
        if (nomeDisciplina != null && !nomeDisciplina.isBlank()) {
            this.nomeDisciplina = nomeDisciplina.trim();
        }
        if (nomeProfessor != null && !nomeProfessor.isBlank()) {
            this.nomeProfessor = nomeProfessor.trim();
        }
    }

    public void atualizarNotas(Double notaPrimeiraUnidade, Double notaSegundaUnidade) {
        this.notaPrimeiraUnidade = notaPrimeiraUnidade;
        this.notaSegundaUnidade = notaSegundaUnidade;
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

    public Double getNotaPrimeiraUnidade() {
        return notaPrimeiraUnidade;
    }

    public void setNotaPrimeiraUnidade(Double notaPrimeiraUnidade) {
        this.notaPrimeiraUnidade = notaPrimeiraUnidade;
    }

    public Double getNotaSegundaUnidade() {
        return notaSegundaUnidade;
    }

    public void setNotaSegundaUnidade(Double notaSegundaUnidade) {
        this.notaSegundaUnidade = notaSegundaUnidade;
    }
}
