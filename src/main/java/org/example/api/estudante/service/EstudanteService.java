package org.example.infra.modulos.service;

import org.example.infra.modulos.dominio.Estudante;
import org.example.infra.modulos.dto.EstudanteRequest;
import org.example.infra.modulos.dto.EstudanteResponse;

// classe responsavel pelas regras de negocio e metodos que serao chamados pelo controller
// contem toda a logica do metodo e todo o metodo que sera utilizado no controller obrigatoriamente deve ser um record(dto)
// nunca usar as entidades puras
public class EstudanteService {

    public EstudanteResponse criarEstudante(EstudanteRequest req) {
        // chamada no banco criando o estudante baseado nas informacoes do EstudanteRequest que o
        // usuario mandou para o sistema
        // criar a entidade e depois converter para o EstudanteResponse
        return null;
    }
}
