package org.example.infra.modulos.dominio;

// classe responsvavel por criar/instanciar a entidade do estudante
// deve possuir valores/parametros da entidade e metodos de dominio
public class Estudante {

    private Long id;
    private String nome;
    private String email;
    private String senha;

    public Estudante(Long id, String nome, String email, String senha) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }

    public Long getId() {
        return id;
    }


    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getSenha() {
        return senha;
    }

    public void atualizarEstudante(String nome, String email, String senha) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }
}
